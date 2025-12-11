package com.ais.saleportal.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CatalogueRequestDTO {
    private String title;
    private String brandName;
    private String objectType;
}
