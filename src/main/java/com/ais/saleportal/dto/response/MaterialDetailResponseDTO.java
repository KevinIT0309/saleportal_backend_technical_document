package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
public class MaterialDetailResponseDTO {

    private String material;
    private String materialName;
    private String imageUrl;
    private String quantity;
    private String unitOfMeasure;
    private String currency;
    private String netPrice;
    private String netValue;
    private String stockQuantity;
    private String weightUnit;
    private String weight;
    private String message;
    private String minimumOrderQuantity;
    private String taxAmount;
    private String taxPercent;
    private String productStatus;
}
