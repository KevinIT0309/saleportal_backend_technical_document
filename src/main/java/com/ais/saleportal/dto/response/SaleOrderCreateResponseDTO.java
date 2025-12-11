package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleOrderCreateResponseDTO {

    private String saleOrderNumber;
    private String MtoOrder;
}
