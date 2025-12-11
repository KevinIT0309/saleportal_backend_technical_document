package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EconomicRequestDTO {

    private String sap_customer_id;//partner
    private String credit_segment;// Bukrs

}
