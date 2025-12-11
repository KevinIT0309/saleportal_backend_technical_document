package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CatalogueResponseDTO {
    private Long id;
    private String title;
    private String fileName;
    private String fileUrl;
    private String thumbnailName;
    private String thumbnailUrl;
    private Boolean isEnabled;
    private String brandName;
    private String objectType;
}
