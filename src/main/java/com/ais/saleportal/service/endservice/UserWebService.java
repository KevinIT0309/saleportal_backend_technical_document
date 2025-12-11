package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.response.AttachmentResponseDTO;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.UserManagement;
import io.vavr.collection.Seq;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class UserWebService {

   private final UserManagement userManagement;
   private final FileUploadManagement fileUploadManagement;

   public UserWebService(UserManagement userManagement, FileUploadManagement fileUploadManagement) {
      this.userManagement = userManagement;
      this.fileUploadManagement = fileUploadManagement;
   }

   @Transactional
   public Try<UserAvatarUpdatedDTO> uploadAvatar(Long userId, MultipartFile file) {
      return userManagement.uploadAvatar(userId, file)
         .map(dto -> new UserAvatarUpdatedDTO(
            fileUploadManagement.getDownloadLink(dto.getUser().getFsAvatarNameOpt().getOrElse(""))
         ));
   }

   @Transactional
   public Try<AttachmentResponseDTO> uploadFile(MultipartFile file, String resourceType) {
      return  userManagement.uploadFile(file, resourceType)
              .map(dto -> {
                 String downloadLink = fileUploadManagement.getDownloadLink(dto.getNameFile());
                 dto.setUrl(downloadLink);
                 return dto;
              });
   }

   @Transactional
   public Try<Seq<AttachmentResponseDTO>> uploadFiles(MultipartFile[] files, String resourceType) {
      return Try.sequence(
        Stream.of(files)
          .map(file -> userManagement.uploadFile(file, resourceType)
                  .map(dto -> {
                     String downloadLink = fileUploadManagement.getDownloadLink(dto.getNameFile());
                     dto.setUrl(downloadLink);
                     return dto;
                  }))
          .collect(Collectors.toList())
      );
   }

   public List<AttachmentResponseDTO> listFiles(String resourceType) {
      return userManagement.listFiles(resourceType);
   }

   public Try<Boolean> setEnabledFile(Long id, Boolean isEnabled) {
      return userManagement.setEnabledFile(id, isEnabled);
   }

   public Try<Boolean> deleteFile(Long id) {
      return userManagement.deleteFile(id);
   }

   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class UserAvatarUpdatedDTO {
      private String avatarUrl;
   }

}
