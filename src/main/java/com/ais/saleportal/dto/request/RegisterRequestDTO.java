package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {

    private String firstName;
    private String lastName;
    private String userStatus;
    private String userType;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String sapCustomerId;
    private String address;
    private String page;
    private String language;
    private Set<String> roles;
    private Set<Long> salePersonAssignmentIds;// provide when user type is External
    private Set<Long> contactPersonAssignmentIds;// provide when user type is External

}
