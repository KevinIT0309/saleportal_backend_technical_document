package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.AuthResponseDTO;
import com.ais.saleportal.dto.response.UserDataResponseDTO;
import io.vavr.control.Try;

import java.util.List;

public interface UserService {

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

    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //


//    Page<User> fetchPage(FetchPageUserRequestDTO dto);

}
