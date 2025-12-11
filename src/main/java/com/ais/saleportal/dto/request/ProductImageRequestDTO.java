package com.ais.saleportal.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductImageRequestDTO {
    private String id;
    private String urlId;
    private String url;
}
