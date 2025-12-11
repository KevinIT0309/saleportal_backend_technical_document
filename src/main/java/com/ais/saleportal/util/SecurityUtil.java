package com.ais.saleportal.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class SecurityUtil {

    public static UserDetails getCurrentCredential(){
        System.out.println("... Security Util processing ...");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null){
            System.out.println(">> Security Util message: not found authentication ");
            return null;
        }
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">> Security Util message: authentication = " + userDetails.getUsername() + " authorities = " + userDetails.getAuthorities());
        return userDetails;
    }

}
