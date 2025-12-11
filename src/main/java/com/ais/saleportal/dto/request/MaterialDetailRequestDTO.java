package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaterialDetailRequestDTO {

    private String material;
    private String unitOfMeasure;
    private double quantity;
    // sap customer space
    private String sap_customer_id;

}
