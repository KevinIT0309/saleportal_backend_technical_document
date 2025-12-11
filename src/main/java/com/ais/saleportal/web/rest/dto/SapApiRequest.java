package com.ais.saleportal.web.rest.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
public class SapApiRequest {

    @NotNull @NotBlank @NotEmpty
    private String sap_api_url;
}
