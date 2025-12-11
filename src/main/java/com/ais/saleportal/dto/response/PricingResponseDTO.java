package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PricingResponseDTO {
    private Long id;
    private String title;
    private String fileName;
    private Boolean isEnabled;
    private String fileUrl;
    private String brandName;
    private String objectType;
}
