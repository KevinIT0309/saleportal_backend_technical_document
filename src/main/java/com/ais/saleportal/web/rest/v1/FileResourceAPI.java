package com.ais.saleportal.web.rest.v1;


import com.ais.saleportal.errors.BaseError;
import com.ais.saleportal.service.endservice.FileSystemWebService;
import com.ais.saleportal.service.endservice.MaterialImageWebService;
import com.ais.saleportal.service.endservice.UserWebService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import io.vavr.control.Try;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class FileResourceAPI {

   private final Logger logger = LoggerFactory.getLogger(this.getClass());
   private final FileSystemWebService fileSystemWebService;
   private final MaterialImageWebService materialImageWebService;
    private final UserWebService userWebService;

   public FileResourceAPI(FileSystemWebService fileSystemWebService, MaterialImageWebService materialImageWebService, UserWebService userWebService) {
      this.fileSystemWebService = fileSystemWebService;
      this.materialImageWebService = materialImageWebService;
      this.userWebService = userWebService;
   }

    @PostMapping("/user:uploadAvatar")
    public ResponseEntity<?> uploadAvatar(@RequestParam("userId") Long userId, @RequestPart("file") MultipartFile file ) throws Throwable {
        return ResponseEntityUtils.processTry(userWebService.uploadAvatar(userId, file));
    }

   @GetMapping("/file:download")
   public HttpEntity<?> downloadFile(@RequestParam("downloadId") String downloadId) throws Throwable {

      final Try<HttpEntity<FileSystemResource>> res = fileSystemWebService.loadFile(downloadId)
         .map(dto -> {
            logger.info("file:download flow : {}" , dto);
            HttpHeaders header = new HttpHeaders();
            header.setContentType(MediaType.valueOf(dto.getContentType()));
            header.set(HttpHeaders.CONTENT_DISPOSITION,
               "inline; filename=" + dto.getFileName().replace(" ", "_"));
            header.setContentLength(dto.getFileLength());
            return new HttpEntity<>(dto.getFileResource(), header);
         });

      if (res.isFailure()) {
         val cause = res.getCause();
         if (cause instanceof BaseError bError && !bError.isSystemError()) {
            return ResponseEntity.ok(BaseResponse.errorEither(cause).getOrElseThrow(e -> e));
         } else {
            throw cause;
         }
      } else {
         return res.get();
      }
   }

   @GetMapping("/material:download")
   public HttpEntity<?> downloadMaterialImage(@RequestParam("materialNumber") String materialNumber) throws Throwable {

      final Try<HttpEntity<FileSystemResource>> res = materialImageWebService.loadMaterialImage(materialNumber)
         .map(dto -> {
            HttpHeaders header = new HttpHeaders();
            header.setContentType(MediaType.valueOf(dto.getContentType()));
            header.set(HttpHeaders.CONTENT_DISPOSITION,
               "inline; filename=" + dto.getFileName().replace(" ", "_"));
            header.setContentLength(dto.getFileLength());
            return new HttpEntity<>(dto.getFileResource(), header);
         });

      if (res.isFailure()) {
         val cause = res.getCause();
         if (cause instanceof BaseError bError && !bError.isSystemError()) {
            return ResponseEntity.ok(BaseResponse.errorEither(cause).getOrElseThrow(e -> e));
         } else {
            throw cause;
         }
      } else {
         return res.get();
      }
   }

    @PostMapping("/user:upload-files")
    public ResponseEntity<?> uploadFiles(@RequestParam MultipartFile[] files, @RequestParam("resourceType") String resourceType) throws Throwable {
        return ResponseEntityUtils.processTry(userWebService.uploadFiles(files, resourceType));
    }

    @GetMapping("/user:get-files")
    public ResponseEntity<?> listFiles(@RequestParam("resourceType") String resourceType) {
        val res = userWebService.listFiles(resourceType);
        return ResponseEntityUtils.processList(io.vavr.collection.List.ofAll(res));
    }

    @PostMapping("/user:upload-file")
    public ResponseEntity<?> uploadFile(@RequestParam MultipartFile file, @RequestParam("resourceType") String resourceType) throws Throwable {
        return ResponseEntityUtils.processTry(userWebService.uploadFile(file, resourceType));
    }

    @PutMapping("/file:enable")
    public ResponseEntity<?> enableFile(@RequestParam Long id) throws Throwable {
        return ResponseEntityUtils.processTryBoolean(
                userWebService.setEnabledFile(id, true));
    }

    @PutMapping("/file:disable")
    public ResponseEntity<?> disableFile(@RequestParam Long id) throws Throwable {
        return ResponseEntityUtils.processTryBoolean(
                userWebService.setEnabledFile(id, false));
    }

    @PutMapping("/file:delete")
    public ResponseEntity<?> deleteFile(@RequestParam Long id) throws Throwable {
        return ResponseEntityUtils.processTryBoolean(
                userWebService.deleteFile(id));
    }

    /* ------------------------------------------------------- */
   /* SAP Material Image Section
   /* ------------------------------------------------------- */
    private static final String SAP_MATERIAL_DIR = "/files/sap-materials/";
    @GetMapping("/sapMaterial:list_file_names")
    public ResponseEntity<List<String>> list_file_names() {
        return ResponseEntity.ok(fileSystemWebService.listFileSystemByDirectory(SAP_MATERIAL_DIR));
    }

    @GetMapping("/sapMaterial:download")
    public HttpEntity<?> download_SapMaterialImage(@RequestParam("materialCode") String materialCode) throws Throwable {

        logger.info(":: download_SapMaterialImage");
        final Try<HttpEntity<FileSystemResource>> res = fileSystemWebService.loadMaterialFile(materialCode)
                .map(dto -> {
                    logger.info("sapMaterial:download flow : {}" , dto);
                    HttpHeaders header = new HttpHeaders();
                    header.setContentType(MediaType.valueOf(dto.getContentType()));
                    header.set(HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=" + dto.getFileName().replace(" ", "_"));
                    header.setContentLength(dto.getFileLength());
                    return new HttpEntity<>(dto.getFileResource(), header);
                });

        if (res.isFailure()) {
            val cause = res.getCause();
            if (cause instanceof BaseError bError && !bError.isSystemError()) {
                return ResponseEntity.ok(BaseResponse.errorEither(cause).getOrElseThrow(e -> e));
            } else {
                throw cause;
            }
        } else {
            return res.get();
        }
    }

}
