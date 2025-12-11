package com.ais.saleportal.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@Builder
public class ProductionOrderResponseDTO {

    @JsonProperty("ORDER")
    private String ORDER;
    @JsonProperty("MATERIAL")
    private String MATERIAL;
    @JsonProperty("SECTION")
    private String SECTION;
    @JsonProperty("PRODUCT_BRAND")
    private String PRODUCT_BRAND;
    @JsonProperty("DRAWING_DESCRIPTION")
    private String DRAWING_DESCRIPTION;
    @JsonProperty("NGAY_SAN_XUAT")
    private String NGAY_SAN_XUAT;
    @JsonProperty("THOI_HAN_BAO_HANH")
    private String THOI_HAN_BAO_HANH;
}
