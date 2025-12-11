package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.ResourceMetadata;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.domain.enumeration.ResourceType;
import com.ais.saleportal.errors.BaseError;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.MaterialRepository;
import com.ais.saleportal.repository.ResourceMetadataRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.tika.Tika;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.Arrays;

@Service
@Slf4j
public class MaterialImageManagement {

    public static String errorLoadingResource = "Resource cannot be loaded";
    public static String errorMaterialNotExist = "Material does not exist";
    public static String errorMaterialImageNotExist = "Material image does not exist";

    @Value("${saleportal.file.materials-dir}")
    private String materialsDir;

    @Value("${saleportal.material.img-url}")
    private String materialImgUrl;

    @Value("${saleportal.material.default-img-path}")
    private String defaultMaterialImgPath;
    private MediaType defaultMaterialMediaType;

    private final MaterialRepository materialRepository;
    private final ResourceMetadataRepository resourceMetadataRepository;

    private final Tika tikaService;

    private final boolean isProdProfile;

    public MaterialImageManagement(MaterialRepository materialRepository,
                                   ResourceMetadataRepository resourceMetadataRepository,
                                   Tika tikaService,
                                   Environment environment

    ) {

        this.materialRepository = materialRepository;
        this.resourceMetadataRepository = resourceMetadataRepository;
        this.tikaService = tikaService;
        this.isProdProfile = Arrays.asList(environment.getActiveProfiles()).contains("prod");
    }

    @PostConstruct
    @SneakyThrows
    private void postConstruct() {
        val defaultMaterialImgPath = findDefaultMaterialPath()
                .getOrElseThrow(e -> e);

        val defaultMaterialImg = defaultMaterialImgPath.toFile();

        defaultMaterialMediaType = detectFileMedia(defaultMaterialImg)
                .getOrElseThrow(e -> e);
    }

    private Try<Path> findInMaterialPath(String materialNumber) {

        return Try.of(() -> {
            Path path;
            if (this.isProdProfile) {
                path = Paths.get(materialsDir).toAbsolutePath();
            } else {

                path = Try.of(() -> new File(".").getCanonicalPath())
                        .toTry(() -> new ErrorSingle(true, errorLoadingResource))
                        .map(url -> Paths.get(url + "/" + materialsDir).toAbsolutePath())
                        .getOrElseThrow(e -> e);
                log.info("============path log =========={}", (path));
            }

            val pathMatcher = FileSystems.getDefault()
                    .getPathMatcher("glob:" + materialNumber + ".{jpg,jpeg,png}");

            log.info("============pathMatcher =========={}",(pathMatcher));

            val matchedFiles = path.toFile().listFiles((file, name) -> pathMatcher.matches(Path.of(name)));


            log.info("============matchedFiles =========={}", matchedFiles);
            if (matchedFiles != null) {
                log.info("============matchedFiles!= null  ==========");
                return Arrays.stream(matchedFiles).findFirst()
                        .map(File::toPath)
                        .orElseThrow(() -> new ErrorSingle(false, errorMaterialImageNotExist));
            } else {
                log.info("============matchedFiles== null  ==========");
                throw new ErrorSingle(true, String.format("%s is not a directory", path));
            }
        });

    }

    private Try<Path> findDefaultMaterialPath() {
        return Try.of(() -> {
            val classLoader = Try.of(() -> getClass().getClassLoader())
                    .getOrElseThrow(e -> new ErrorSingle(true, errorLoadingResource));

            val resource = classLoader.getResource(defaultMaterialImgPath);
            if (resource == null) {
                throw new ErrorSingle(true, String.format("Resource (%s) does not exist", defaultMaterialImgPath));
            } else {
                return new File(resource.toURI()).toPath();
            }
        });
    }

    private Try<MediaType> detectFileMedia(File file) {
        return Try.of(() -> {
            Metadata md = new Metadata();
            val bis = new BufferedInputStream(new FileInputStream(file));
            val mediaType = tikaService.getDetector().detect(bis, md);
            bis.close();
            return mediaType;
        });
    }

    public String getMaterialImgUrl(String materialNumber) {
        return String.format(materialImgUrl, URLEncoder.encode(materialNumber, StandardCharsets.UTF_8));
    }

    @Data
    @AllArgsConstructor
    public static class FileDownloadDTO {
        private FileSystemResource fileResource;
        private String fileName;
        private String contentType;
        private long fileLength;
    }




    @Transactional
    public Try<FileDownloadDTO> loadMaterialImage(String materialNumber) {
        return Try.of(() -> {

            val material
                    = materialRepository.findByMaterialNumber(materialNumber);

            if (material.isEmpty()) {

                val defaultMaterialImgPath = findDefaultMaterialPath()
                        .getOrElseThrow(e -> e);

                val defaultMaterialImg = defaultMaterialImgPath.toFile();

                // Then return the default image url instead of returning error
                return new FileDownloadDTO(new FileSystemResource(defaultMaterialImgPath),
                        defaultMaterialImgPath.getFileName().toString(),
                        defaultMaterialMediaType.toString(), defaultMaterialImg.length());
            }

            val materialGet = material.get();
            if (materialGet.getFsImageName() != null) {
                // Try fetching the current associated imageSource for this material
                val fsImageName = materialGet.getFsImageName();
                val currentPath = Paths.get(materialsDir + "/" + fsImageName).toAbsolutePath();
                val currentFile = currentPath.toFile();

                val resourceMetadata = resourceMetadataRepository.findByFsFileName(fsImageName)
                        .getOrElseThrow(() -> new ErrorSingle(true,
                                String.format(
                                        "Error fetching material image on file system (%s). Most likely because the file exist but no metadata found. This is a data consistency issue",
                                        fsImageName)));

                if (currentFile.isFile()) {
                    log.debug("Fetch existing image for material number {}", materialNumber);
                    return new FileDownloadDTO(
                            new FileSystemResource(currentFile),
                            fsImageName, resourceMetadata.getContentType(), currentFile.length());
                }
                else {
                    // If the file (of the current associated imageSource) does not exist in the materials folder,
                    // we have 2 cases:

                    val tryNewPath = findInMaterialPath(materialNumber);

                    if (tryNewPath.isSuccess()) {
                        // In case there is another file with material number as filename exists: We update the fsFileName of
                        // material's imageResource to that filename and return the file to user.
                        val newFile = tryNewPath.get().toFile();

                        val mediaType = detectFileMedia(newFile)
                                .getOrElseThrow(e -> e);

                        val now = Instant.now();
                        resourceMetadata.setFsFileName(newFile.getName());
                        resourceMetadata.setLastModifiedDate(now);
                        val updatedImageSource = resourceMetadataRepository.save(resourceMetadata);
                        materialGet.setFsImageName(updatedImageSource.getFsFileName());
                        materialRepository.save(materialGet);

                        log.debug("Found new image for material number {}, its imageSource is updated", materialNumber);
                        return new FileDownloadDTO(
                                new FileSystemResource(newFile),
                                newFile.getName(), mediaType.toString(), newFile.length());
                    } else {
                        val failure = tryNewPath.getCause();

                        if (failure instanceof BaseError bError) {
                            if (errorMaterialImageNotExist.equals(bError.getMessage())) {
                                // In case no file with material number as filename exists, but we have the material in db: We
                                // return user error. This is not technically a user error since it essentially means ALP staff
                                // haven't created the material file. It is much more awkward to return 500 internal server
                                // error in this case.
                                throw new ErrorSingle(false,
                                        String.format("Image for material number (%s) does not exist.", materialNumber));

                            }
                        }
                        throw failure;
                    }
                }
            } else {
                val tryPath = findInMaterialPath(materialGet.getMaterialNumber());

                if (tryPath.isSuccess()) {
                    val newFile = tryPath.get().toFile();

                    val mediaType = detectFileMedia(newFile)
                            .getOrElseThrow(e -> e);

                    val newImageResource = new ResourceMetadata();

                    val now = Instant.now();
                    newImageResource.setCreatedBy("");
                    newImageResource.setCreatedDate(now);
                    newImageResource.setLastModifiedBy("");
                    newImageResource.setLastModifiedDate(now);

                    newImageResource.setFsFileName(newFile.getName());
                    newImageResource.setResourceType(ResourceType.MATERIAL_IMAGE);
                    newImageResource.setContentType(mediaType.toString());

                    val savedImageResource = resourceMetadataRepository.save(newImageResource);
                    materialGet.setFsImageName(savedImageResource.getFsFileName());
                    materialRepository.save(materialGet);

                    log.debug("Found image for material number {}, but no imageSource associated, a new imageSource is created", materialNumber);
                    return new FileDownloadDTO(
                            new FileSystemResource(newFile),
                            newFile.getName(), mediaType.toString(), newFile.length());
                } else {
                    val failure = tryPath.getCause();

                    if (failure instanceof BaseError bError) {
                        if (errorMaterialImageNotExist.equals(bError.getMessage())) {
                            // In case no file with material number as filename exists, and no material with material number
                            // exists in db: We return user error. This is not technically a user error since it essentially
                            // means ALP staff haven't created the material file. It is much more awkward to return 500
                            // internal server error in this case.
//                     throw new ErrorSingle(false,
//                        String.format("Image for material number (%s) does not exist.", materialNumber));

                            // We now log the error
                            log.error(String.format("Image for material number (%s) does not exist.", materialNumber));


                            val defaultMaterialImgPath = findDefaultMaterialPath()
                                    .getOrElseThrow(e -> e);

                            val defaultMaterialImg = defaultMaterialImgPath.toFile();

                            // Then return the default image url instead of returning error
                            return new FileDownloadDTO(new FileSystemResource(defaultMaterialImgPath),
                                    defaultMaterialImgPath.getFileName().toString(),
                                    defaultMaterialMediaType.toString(), defaultMaterialImg.length());
                        }
                    }
                    throw failure;
                }
            }
        });
    }


    @Transactional
    public Try<FileDownloadDTO> loadSapMaterialImage(String materialCode) {
        return Try.of(() -> {

            val currentPath = Paths.get(materialsDir + "/" + materialCode).toAbsolutePath();
            log.info(":: currentPath = {}", currentPath.toString());
            log.info(":: toAbsolutePath = {}", currentPath.toAbsolutePath().toString());
            val currentFile = currentPath.toFile();


            log.info(":: currentPath = {}", currentPath.toString());
            log.info(":: exists = {}", currentFile.exists());
            log.info(":: isFile = {}", currentFile.isFile());
            log.info(":: canRead = {}", currentFile.canRead());

            if (currentFile.isFile()) {
                log.info("Fetch existing image for material materialCode {}", materialCode);
                return new FileDownloadDTO(
                        new FileSystemResource(currentFile),
                        materialCode, "image/jpeg", currentFile.length());
            }
            else {
                log.info("Fetch existing image for material failured");
                return null;
            }

        });
    }


}
