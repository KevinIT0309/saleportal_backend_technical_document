package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SapCustomerCreateRequestDTO {

    @NotNull
    private String customer;
    @NotNull
    private String name1;
    @NotNull
    private String name2;

    private String phone_number;

    private String telephone_number;

    private String email;

    @NotNull
    private String street;
    @NotNull
    private String house_number;
    @NotNull
    private String postal_code;
    @NotNull
    private String city;
    @NotNull
    private String country;
    private String country_desc;

    private String ship_to_flag; // 'X' = true, '' = false

    List<ShipToParty> ship_to_parties = new ArrayList<>();

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ShipToParty {
        @NotNull
        private String customer;
    }

}
