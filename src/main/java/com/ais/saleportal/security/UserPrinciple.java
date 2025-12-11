package com.ais.saleportal.security;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.Language;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
/*
 *** Created by DuyKhanh on : 01/11/2020
 */
public class UserPrinciple implements UserDetails {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String firstName;
    private String lastName;
    private UserStatus userStatus;
    private UserType userType;
    private String email;
    private String phone;
    private String sapCustomerId;
    private String address;
    private Page page;
    private Language language;

    private String username;
    @JsonIgnore
    private String password;
    private Collection<? extends GrantedAuthority> authorities;


    /*----------------------------------------*/
    public UserPrinciple(Long id,
                         String firstName,
                         String lastName,
                         UserStatus userStatus,
                         UserType userType,
                         String email,
                         String phone,
                         String sapCustomerId,
                         String address,
                         Page page,
                         Language language,
                         String username,
                         String password,
                         Collection<? extends GrantedAuthority> authorities){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.userStatus = userStatus;
        this.userType = userType;
        this.email = email;
        this.phone = phone;
        this.sapCustomerId = sapCustomerId;
        this.address = address;
        this.page = page;
        this.language = language;
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    public static UserPrinciple build(User user){
        List<GrantedAuthority> authorities = user.getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getRoleName().name()))
                .collect(Collectors.toList());

        return new UserPrinciple(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUserStatus(),
                user.getUserType(),
                user.getEmail(),
                user.getPhone(),
                user.getSapCustomerId(),
                user.getAddress(),
                user.getPage(),
                user.getLanguage(),
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }
    /*----------------------------------------*/

    /* ------- addition ------- */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public UserStatus getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(UserStatus userStatus) {
        this.userStatus = userStatus;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSapCustomerId() {
        return sapCustomerId;
    }

    public void setSapCustomerId(String sapCustomerId) {
        this.sapCustomerId = sapCustomerId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Page getPage() {
        return page;
    }

    public void setPage(Page page) {
        this.page = page;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    /* ------- addition ------- */


    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserPrinciple userPrinciple = (UserPrinciple) o;
        return Objects.equals(id, userPrinciple.id);
    }

}
