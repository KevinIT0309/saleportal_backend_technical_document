package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.InventoryMaterialReportRequestDTO;
import com.ais.saleportal.service.endservice.InventoryReportService;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class InventoryReportResourceAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private InventoryReportService inventoryReportService;

    @PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
    @PostMapping("/inventory:material")
    public ResponseEntity<?> inventory_material(@RequestBody @Valid InventoryMaterialReportRequestDTO dto){

        logger.info(">>>>> Rest request to retrieve inventory material");
        val result = inventoryReportService.inventory_material(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Fetch inventory material success", 200), HttpStatus.OK
        );
    }


//    @GetMapping("/getSAPData/{sap_api_name}")
//    public ResponseEntity<?> sap_api(@PathVariable("sap_api_name") String sap_api_name, @RequestParam("filter") String filter){
//
//        logger.info(">>>>> Rest request to retrieve inventory material");
//        val result = inventoryReportService.inventory_material(dto);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch inventory material success", 200), HttpStatus.OK
//        );
//    }

}
