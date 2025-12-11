package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class F4HelpPossibleEntryCreateRequestDTO {

    @NotNull @NotBlank
    private String entryValue;

    @NotNull @NotBlank
    private String entryDescription;

    // embedded info
    private Long parentID;// f4HelpPossibleField_ID

}
