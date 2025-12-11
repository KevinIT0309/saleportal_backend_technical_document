package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInternalUpdateRequestDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String userStatus;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String address;
    private String page;
    private String language;
    private Set<String> roles;

}