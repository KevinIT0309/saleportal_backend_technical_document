package com.ais.saleportal.dto.response;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.domain.Role;
import com.ais.saleportal.domain.enumeration.Language;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDTO {

    private Long id;// add more
    private String fullName;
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
    private String avatarUrl;

    private String username;
    private String token;
    private String refreshToken;
    private List<String> roles;

    private List<Notification> notifications = new ArrayList<>();

    private List<UserInfo> userCategories = new ArrayList<>();

    private List<UserInfo> contactPersons = new ArrayList<>();

    private Set<GroupInfo> groups = new HashSet<>();

    private SapCustomerInfoEmbedded sapCustomerEmbedded;// have data when is Customer

    private List<SapCustomerInfoEmbedded> partyAddressList = new ArrayList<>(); // have data when is Customer

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UserInfo {
        private Long id;

        private String credentialName;
        private String fullName;
        private String firstName;
        private String lastName;
        private UserType userType;
        private UserStatus userStatus;
        private String email;
        private String phone;
        private String address;
        private String fsAvatarName;
        private String sapCustomerId;
        private List<SapCustomerInfoEmbedded> partyAddressList = new ArrayList<>();

        private Set<Role> roles = new HashSet<>();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GroupInfo {
        private Long id;
        private String name;
        private String description;
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SapCustomerInfoEmbedded {
        @JsonProperty("Customer")
        private String Customer;
        @JsonProperty("Name1")
        private String Name1;
        @JsonProperty("Name2")
        private String Name2;

        @JsonProperty("PhoneNumber")
        private String PhoneNumber;
        @JsonProperty("TelephoneNumber")
        private String TelephoneNumber;
        @JsonProperty("Email")
        private String Email;

        @JsonProperty("Street")
        private String Street;
        @JsonProperty("HouseNumber")
        private String HouseNumber;
        @JsonProperty("PostalCode")
        private String PostalCode;
        @JsonProperty("City")
        private String City;
        @JsonProperty("Country")
        private String Country;
        @JsonProperty("CountryDesc")
        private String CountryDesc;

    }

}
