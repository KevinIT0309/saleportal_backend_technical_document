package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterForSapUserRequestDTO {

    private String userstatus;
    private String usertype;
    private String username;
    private String password;
    private String page;
    private String language;
    private String sapcustomerid;
    private Set<Roles> roles;
    private String fullname;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Roles {
        private String role;
    }
}
