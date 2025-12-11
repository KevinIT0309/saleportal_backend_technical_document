package com.ais.saleportal.dto.request;

import com.ais.saleportal.domain.enumeration.ObjectType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class F4HelpFieldCreateRequestDTO {

    @NotNull
    private ObjectType objectType;
    @NotNull @NotBlank
    private String fieldName;
    @NotNull @NotBlank
    private String fieldDescription;
}
