package com.ais.saleportal.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {
    private String id;
    private String materialNumber;
    private String salesMatNumber;
    private List<ProductImageResponseDTO> images;
}
