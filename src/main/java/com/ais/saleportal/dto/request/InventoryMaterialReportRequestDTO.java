package com.ais.saleportal.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryMaterialReportRequestDTO {

    private String plant;
    private String material_type;
    private String material_group;
    private List<String> materials;

}
