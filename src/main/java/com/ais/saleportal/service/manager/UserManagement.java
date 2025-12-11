package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.AttachmentResponseDTO;
import com.ais.saleportal.dto.response.AuthResponseDTO;
import com.ais.saleportal.dto.response.UserDataResponseDTO;
import com.ais.saleportal.service.endservice.UserWebService;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserManagement {

    String userNotFoundError = "User not found";
    String resizeAvatarError = "User Avatar resize failed";


    // auth space
    Try<AuthResponseDTO> login(LoginRequestDTO dto);

    Try<AuthResponseDTO> register(RegisterRequestDTO dto);

    Try<AuthResponseDTO> register(RegisterForSapUserRequestDTO dto);

    Try<Boolean> resetPassword(ResetPasswordRequestDTO dto);

    Try<AuthResponseDTO> profile();
    // auth space

    Try<User> getOne(Long id);

    List<UserDataResponseDTO> list();

    List<UserDataResponseDTO> list_customer();

    Try<User> update_internal(UserInternalUpdateRequestDTO dto);

    Try<User> update_external(UserExternalUpdateRequestDTO dto);

    Try<User> delete_user(Long id);

    Try<User> update_customer(CustomerUpdateRequestDTO dto);

    Try<UserAvatarUpdatedDTO> uploadAvatar(Long userId, MultipartFile file);

    Try<AttachmentResponseDTO> uploadFile(MultipartFile file, String resourceType);

    List<AttachmentResponseDTO> listFiles(String resourceType);

    Try<Boolean> setEnabledFile(Long id, Boolean isEnabled);

    Try<Boolean> deleteFile(Long id);

    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //
//    Page<User> fetchPage(FetchPageUserRequestDTO dto);


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    class UserAvatarUpdatedDTO {
        User user;
    }

}
