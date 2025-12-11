package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.InventoryMaterialReportRequestDTO;
import com.ais.saleportal.dto.response.InventoryMaterialReportResponseDTO;

import java.util.List;

public interface InventoryReportService {

    List<InventoryMaterialReportResponseDTO> inventory_material(InventoryMaterialReportRequestDTO dto);

}
