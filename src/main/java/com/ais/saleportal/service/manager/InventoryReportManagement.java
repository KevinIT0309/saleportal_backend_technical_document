package com.ais.saleportal.service.manager;

import com.ais.saleportal.dto.request.InventoryMaterialReportRequestDTO;
import com.ais.saleportal.dto.response.InventoryMaterialReportResponseDTO;

import java.util.List;

public interface InventoryReportManagement {

    List<InventoryMaterialReportResponseDTO> inventory_material(InventoryMaterialReportRequestDTO dto);

}
