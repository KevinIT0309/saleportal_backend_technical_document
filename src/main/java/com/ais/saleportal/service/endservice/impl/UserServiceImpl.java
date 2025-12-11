package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.AuthResponseDTO;
import com.ais.saleportal.dto.response.UserDataResponseDTO;
import com.ais.saleportal.service.endservice.UserService;
import com.ais.saleportal.service.manager.UserManagement;
import com.ais.saleportal.service.validation.UserValidation;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserManagement userManagement;
    private final UserValidation userValidation;

    @Override
    public Try<AuthResponseDTO> login(LoginRequestDTO dto) {
        return userManagement.login(dto);
    }

    @Override
    public Try<AuthResponseDTO> register(RegisterRequestDTO dto) {
        String messageValidation = userValidation.validationRegister(dto);
        if (!messageValidation.equals("success")){
            return Try.failure(new Exception(messageValidation));
        }
        return userManagement.register(dto);
    }

    @Override
    public Try<AuthResponseDTO> register(RegisterForSapUserRequestDTO dto) {
        return userManagement.register(dto);
    }

    @Override
    public Try<Boolean> resetPassword(ResetPasswordRequestDTO dto) {
        return userManagement.resetPassword(dto);
    }

    @Override
    public Try<AuthResponseDTO> profile() {
        return userManagement.profile();
    }

    @Override
    public Try<User> getOne(Long id) {
        return userManagement.getOne(id);
    }

    @Override
    public List<UserDataResponseDTO> list() {
        return userManagement.list();
    }

    @Override
    public List<UserDataResponseDTO> list_customer() {
        return userManagement.list_customer();
    }

    @Override
    public Try<User> update_internal(UserInternalUpdateRequestDTO dto) {
        String messageValidation = userValidation.validationUpdateInternal(dto);
        if (!messageValidation.equals("success")){
            return Try.failure(new Exception(messageValidation));
        }
        return userManagement.update_internal(dto);
    }

    @Override
    public Try<User> update_external(UserExternalUpdateRequestDTO dto) {
        String messageValidation = userValidation.validationUpdateExternal(dto);
        if (!messageValidation.equals("success")){
            return Try.failure(new Exception(messageValidation));
        }
        return userManagement.update_external(dto);
    }

    @Override
    public Try<User> delete_user(Long id) {
        return userManagement.delete_user(id);
    }

    @Override
    public Try<User> update_customer(CustomerUpdateRequestDTO dto) {
        String messageValidation = userValidation.validationUpdateCustomer(dto);
        if (!messageValidation.equals("success")){
            return Try.failure(new Exception(messageValidation));
        }
        return userManagement.update_customer(dto);
    }

    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //



//    @Override
//    public Page<User> fetchPage(FetchPageUserRequestDTO dto) {
//        return userManagement.fetchPage(dto);
//    }
}
