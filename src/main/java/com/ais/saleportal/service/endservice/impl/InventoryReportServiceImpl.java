package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.dto.request.InventoryMaterialReportRequestDTO;
import com.ais.saleportal.dto.response.InventoryMaterialReportResponseDTO;
import com.ais.saleportal.service.endservice.InventoryReportService;
import com.ais.saleportal.service.manager.InventoryReportManagement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryReportServiceImpl implements InventoryReportService {

    @Autowired
    private InventoryReportManagement inventoryReportManagement;

    @Override
    public List<InventoryMaterialReportResponseDTO> inventory_material(InventoryMaterialReportRequestDTO dto) {
        return inventoryReportManagement.inventory_material(dto);
    }
}
