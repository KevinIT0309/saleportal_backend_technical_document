package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.ResourceMetadata;
import com.ais.saleportal.domain.enumeration.ResourceType;
import com.ais.saleportal.dto.enumeration.FileError;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.ResourceMetadataRepository;
import com.ais.saleportal.service.image.ImageProcessingService;
import com.google.common.base.Strings;
import io.vavr.Function2;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.tika.Tika;
import org.apache.tika.metadata.Metadata;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;

@Service
@Slf4j
public class FileUploadManagement {

   public static String errorFileCannotBeEmpty = "File cannot be empty";
   public static String errorFileIsNotPdf = "File is not a PDF file";
   public static String errorLoadingResource = "Resource cannot be loaded";
   public static String errorFileIsNotImage = "File is not a valid image file";
   public static String errorFileMetadataNotExist = "File metadata does not exist";

   private final ResourceMetadataRepository resourceMetadataRepository;

   private final ImageProcessingService imageProcessingService;

   private final Tika tikaService;

   private final boolean isProdProfile;

   @Value("${saleportal.file.upload-dir}")
   private String uploadDir;

   @Value("${saleportal.file.sap-materials-dir}")
   private String sapMaterialDir;

   @Value("${saleportal.file.download-url}")
   private String fileDownloadUrl;

   private SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy-hhmmss.SSS");

   public FileUploadManagement(ResourceMetadataRepository resourceMetadataRepository, ImageProcessingService imageProcessingService, Tika tikaService, Environment environment) {
      this.resourceMetadataRepository = resourceMetadataRepository;
      this.imageProcessingService = imageProcessingService;
      this.tikaService = tikaService;
      this.isProdProfile = Arrays.asList(environment.getActiveProfiles()).contains("prod");
   }

   private Try<Path> getPathSapMaterials(String fileName) {
      if (this.isProdProfile) {
         Path path = Paths.get(sapMaterialDir + fileName);
         log.info(":: url = {}", sapMaterialDir + fileName);
         log.info(":: absolute path: {}", path.toString());
         return Try.of(() -> Paths.get(sapMaterialDir + fileName));
      } else {
         return Try.of(() -> new File(".").getCanonicalPath())
                 .toTry(() -> new ErrorSingle(true, FileError.LOADING_RESOURCE_FAILED.getMessage()))
                 .map(url -> Paths.get(url + "/" + sapMaterialDir + fileName).toAbsolutePath());
      }
   }

   private Try<Path> getPath(String fileName) {

      if (this.isProdProfile) {
         Path path = Paths.get(uploadDir + fileName);
         log.info(":: url = {}", uploadDir + fileName);
         log.info(":: absolute path: {}", path.toString());
         return Try.of(() -> Paths.get(uploadDir + fileName));
      } else {
         return Try.of(() -> new File(".").getCanonicalPath())
            .toTry(() -> new ErrorSingle(true, FileError.LOADING_RESOURCE_FAILED.getMessage()))
            .map(url -> Paths.get(url + "/" + uploadDir + fileName).toAbsolutePath());
      }
   }

   public Try<ResourceMetadata> savePdf(MultipartFile file, ResourceType resourceType) {
      if (file.isEmpty()) {
         return Try.failure(new ErrorSingle(false, FileError.FILE_CANNOT_BE_EMPTY.getMessage()));
      }

      return Try.of(() -> {
         val fileType = tikaService.detect(file.getInputStream());
         if ("application/pdf".equals(fileType)) {

            String fileName = String.format("File_%s_%s", sdf.format(new Date()), file.getOriginalFilename());

            Path path = getPath(fileName).get();

            // Save the file
            Files.copy(file.getInputStream(), path);

            val newResourceMetadata = new ResourceMetadata();

            val now = Instant.now();
            newResourceMetadata.setCreatedBy("");
            newResourceMetadata.setCreatedDate(now);
            newResourceMetadata.setLastModifiedBy("");
            newResourceMetadata.setLastModifiedDate(now);

            newResourceMetadata.setFsFileName(fileName);
            newResourceMetadata.setResourceType(resourceType);
            newResourceMetadata.setContentType(fileType);

            return Try.of(() -> resourceMetadataRepository.save(newResourceMetadata))
               .onFailure(e -> this.removeFile(fileName))
               .get();
         } else {
            throw new ErrorSingle(false, FileError.FILE_IS_NOT_PDF.getMessage());
         }
      });
   }

   public Try<ResourceMetadata> saveFile(MultipartFile file, ResourceType resourceType) {
      if (file.isEmpty()) {
         return Try.failure(new ErrorSingle(false, FileError.FILE_CANNOT_BE_EMPTY.getMessage()));
      }

      return Try.of(() -> {
         val fileType = tikaService.detect(file.getInputStream());
         String fileName = String.format("File_%s_%s", sdf.format(new Date()), file.getOriginalFilename());

         Path path = getPath(fileName).get();

         // Save the file
         Files.copy(file.getInputStream(), path);

         val newResourceMetadata = new ResourceMetadata();

         val now = Instant.now();
         newResourceMetadata.setCreatedBy("");
         newResourceMetadata.setCreatedDate(now);
         newResourceMetadata.setLastModifiedBy("");
         newResourceMetadata.setLastModifiedDate(now);

         newResourceMetadata.setFsFileName(fileName);
         newResourceMetadata.setResourceType(resourceType);
         newResourceMetadata.setContentType(fileType);
         newResourceMetadata.setIsEnabled(false);

         return Try.of(() -> resourceMetadataRepository.save(newResourceMetadata))
                 .onFailure(e -> this.removeFile(fileName))
                 .get();
      });
   }

   public Try<ResourceMetadata> saveImage(MultipartFile file, ResourceType resourceType) {
      if (file.isEmpty()) {
         return Try.failure(new ErrorSingle(false, FileError.FILE_CANNOT_BE_EMPTY.getMessage()));
      }

      return Try.of(() -> {

         Metadata md = new Metadata();
         val mediaType = tikaService.getDetector().detect(new BufferedInputStream(file.getInputStream()), md);

         if ("image".equals(mediaType.getType()) && !"svg+xml".equals(mediaType.getSubtype())) {
            byte[] bytes = file.getBytes();

            String fileName = String.format("%s_%s", sdf.format(new Date()), file.getOriginalFilename());

            Path path = getPath(fileName).get();

            // Save the file
            Files.write(path, bytes);

            val newResourceMetadata = new ResourceMetadata();

            val now = Instant.now();
            newResourceMetadata.setCreatedBy("");
            newResourceMetadata.setCreatedDate(now);
            newResourceMetadata.setLastModifiedBy("");
            newResourceMetadata.setLastModifiedDate(now);

            newResourceMetadata.setFsFileName(fileName);
            newResourceMetadata.setResourceType(resourceType);
            newResourceMetadata.setContentType(mediaType.toString());

            return Try.of(() -> resourceMetadataRepository.save(newResourceMetadata))
               .onFailure(e -> this.removeFile(fileName))
               .get();

         } else {
            throw new ErrorSingle(false, FileError.FILE_IS_NOT_IMAGE.getMessage());
         }

      });
   }

   public Try<ResourceMetadata> saveImageWithPreprocessing(
      MultipartFile file, ResourceType resourceType,
      Function2<BufferedImage, ImageProcessingService, Try<BufferedImage>> preprocessor
   ) {
      return Try.of(() -> {

         Metadata md = new Metadata();
         val mediaType = tikaService.getDetector().detect(new BufferedInputStream(file.getInputStream()), md);

         if ("image".equals(mediaType.getType())) {
//            byte[] bytes = file.getBytes();

            String fileName = String.format("%s_%s", sdf.format(new Date()), file.getOriginalFilename());

            Path path = getPath(fileName).get();

            val mpfImage = ImageIO.read(new ByteArrayInputStream(file.getBytes()));

            val processedImage = preprocessor.apply(mpfImage, imageProcessingService)
               .getOrElseThrow(e -> e);

            // Save the file
            // nthoang: List of compatible file extensions that can be returned when invoke mediaType.getSubType():
            // gif, jpeg, png, webp
            // svg image might not work becomes it has this mimetype: image/svg+xml
            // https://developer.mozilla.org/en-US/docs/Web/HTTP/Basics_of_HTTP/MIME_types
            ImageIO.write(processedImage, mediaType.getSubtype(), path.toFile());


            val newResourceMetadata = new ResourceMetadata();

            val now = Instant.now();
            newResourceMetadata.setCreatedBy("");
            newResourceMetadata.setCreatedDate(now);
            newResourceMetadata.setLastModifiedBy("");
            newResourceMetadata.setLastModifiedDate(now);

            newResourceMetadata.setFsFileName(fileName);
            newResourceMetadata.setResourceType(resourceType);
            newResourceMetadata.setContentType(mediaType.toString());

            return Try.of(() -> resourceMetadataRepository.save(newResourceMetadata))
               .onFailure(e -> this.removeFile(fileName))
               .get();

         } else {
            throw new ErrorSingle(false, FileError.FILE_IS_NOT_IMAGE.getMessage());
         }

      });
   }

   public Try<FileDownloadDTO> loadFile(String downloadId) {
      return Try.of(() -> {
         Path path = getPath(downloadId).get();

         val resourceMetadata = resourceMetadataRepository.findByFsFileName(downloadId)
            .toTry(() -> new ErrorSingle(false, FileError.FILE_METADATA_NOT_EXIST.getMessage()))
            .get();

         val file = path.toFile();
         return new FileDownloadDTO(
            new FileSystemResource(file),
            file.getName(), resourceMetadata.getContentType(), file.length());
      });
   }

   public List<ResourceMetadata> listFiles(String resourceType) {
      return resourceMetadataRepository.findAllByResourceType(ResourceType.valueOf(resourceType));
   }

   public List<String> listFileSystemByDirectory(String directory) {

      File folder = new File(directory);
      if (!folder.exists() || !folder.isDirectory()) {
         return Collections.emptyList();
      }
      String[] files = folder.list((dir, name) -> new File(dir, name).isFile());
      if (files == null) {
         return Collections.emptyList();
      }
      return Arrays.asList(files);
   }

   public Try<FileDownloadDTO> loadMaterialFile(String materialCode) {
      return Try.of(() -> {
         Path path = getPathSapMaterials(materialCode).get();
         val file = path.toFile();
         return new FileDownloadDTO(
              new FileSystemResource(file),
              file.getName(), "image/jpeg", file.length());
      });
   }

   public Try<Boolean> setEnabledFileById(Long id, Boolean isEnabled) {
      return Try.of(() -> {

         val metadata = resourceMetadataRepository.findById(id)
                 .orElseThrow(() -> new ErrorSingle(false, FileError.FILE_METADATA_NOT_EXIST.getMessage()));

         val now = Instant.now();
         metadata.setIsEnabled(isEnabled);
         metadata.setLastModifiedDate(now);

         resourceMetadataRepository.save(metadata);

         return true;

      });
   }

   public Try<Boolean> deleteFileById(Long id) {
      return Try.of(() -> {

         val metadata = resourceMetadataRepository.findById(id)
                 .orElseThrow(() -> new ErrorSingle(false, FileError.FILE_METADATA_NOT_EXIST.getMessage()));

         resourceMetadataRepository.delete(metadata);

         Path path = getPath(metadata.getFsFileName()).get();

         return path.toFile().delete();

      });
   }

   public Try<Boolean> removeFile(String fsFilename) {
      return Try.of(() -> {

         val metadata = resourceMetadataRepository.findByFsFileName(fsFilename)
            .toTry(() -> new ErrorSingle(false, FileError.FILE_METADATA_NOT_EXIST.getMessage()))
            .get();

         resourceMetadataRepository.delete(metadata);

         Path path = getPath(fsFilename).get();

         return path.toFile().delete();

      });
   }

   public <T> Try<T> startTransaction(Function<Transaction, Try<T>> block) {
      val transaction = new Transaction(this, new ArrayList<>());
      return block.apply(transaction)
         .onFailure(e -> {
               log.info("Rollback File System transaction");
               transaction.compensationActions.forEach(action -> action.accept(true));
            }
         );
   }

   public String getDownloadLink(String downloadId) {
      if (Strings.isNullOrEmpty(downloadId)) {
         return "";
      }
      return String.format(fileDownloadUrl, URLEncoder.encode(downloadId, StandardCharsets.UTF_8));
   }


   @Data
   @AllArgsConstructor
   public static class Transaction {

      private FileUploadManagement service;
      private java.util.List<Consumer<Boolean>> compensationActions;

      public Try<ResourceMetadata> savePdf(MultipartFile file, ResourceType resourceType) {
         return Try.of(() -> {
            val metadata = service.savePdf(file, resourceType)
               .getOrElseThrow(e -> e);

            compensationActions.add(v -> service.removeFile(metadata.getFsFileName()));
            return metadata;
         });
      }

      public Try<ResourceMetadata> saveFile(MultipartFile file, ResourceType resourceType) {
         return Try.of(() -> {
            val metadata = service.saveFile(file, resourceType)
                    .getOrElseThrow(e -> e);

            compensationActions.add(v -> service.removeFile(metadata.getFsFileName()));
            return metadata;
         });
      }

      public Try<ResourceMetadata> saveImage(MultipartFile file, ResourceType resourceType) {
         return Try.of(() -> {
            val metadata = service.saveImage(file, resourceType)
               .getOrElseThrow(e -> e);

            compensationActions.add(v -> service.removeFile(metadata.getFsFileName()));
            return metadata;
         });
      }

      public Try<ResourceMetadata> saveImageWithPreprocessing(
         MultipartFile file, ResourceType resourceType,
         Function2<BufferedImage, ImageProcessingService, Try<BufferedImage>> preprocessor
      ) {
         return Try.of(() -> {
            val metadata = service.saveImageWithPreprocessing(file, resourceType, preprocessor)
               .getOrElseThrow(e -> e);

            compensationActions.add(v -> service.removeFile(metadata.getFsFileName()));
            return metadata;
         });
      }

   }

   @Data
   @AllArgsConstructor
   public static class FileDownloadDTO {
      private FileSystemResource fileResource;
      private String fileName;
      private String contentType;
      private long fileLength;
   }
}
