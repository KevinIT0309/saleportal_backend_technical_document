package com.ais.saleportal.dto.response;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.domain.enumeration.Language;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDataResponseDTO {

    private Long id;
    private String fullName;
    private String firstName;
    private String lastName;
    private UserStatus userStatus;
    private UserType userType;
    private String email;
    private String phone;
    private String sapCustomerId;
    private String address;
//    private String saleOrg;
//    private String distribution;
//    private String division;
    private Page page;
    private Language language;
    private String username;
    private List<String> roles;
    private List<UserInfo> userCategories = new ArrayList<>();
    private List<UserInfo> contactPersons = new ArrayList<>();


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UserInfo {
        private Long id;
        private String fullName;
        private String firstName;
        private String lastName;
        private UserType userType;
        private UserStatus userStatus;
        private String email;
        private String phone;
        private String address;
        private String sapCustomerId;
    }
}
