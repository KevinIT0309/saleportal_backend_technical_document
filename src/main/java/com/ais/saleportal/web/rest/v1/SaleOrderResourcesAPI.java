package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.ProductionOrderRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderCreateRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderUpdateRequestDTO;
import com.ais.saleportal.service.endservice.SaleOrderService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
@Slf4j
public class SaleOrderResourcesAPI {



    @Autowired
    private SaleOrderService saleOrderService;

//    @PreAuthorize("isAuthenticated()")
//    @GetMapping("/so:list")
//    public ResponseEntity<?> list(){
//        log.info(">>>>> Rest request to retrieve Sale Order List");
//        val result = saleOrderService.list();
//        return new ResponseEntity<>(result.get(), HttpStatus.OK);
//    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/so_customer")
    public ResponseEntity<?> so_customer(@RequestParam("sap_api_url") String sap_api_url, @RequestParam("sap_customer_id") String sap_customer_id){
        log.info(">>>>> :: Rest request to [so_customer] - RequestParams (sap_api_url, sap_customer_id) = ({}, {})", sap_api_url, sap_customer_id);
        val result = saleOrderService.customer_so(sap_api_url, sap_customer_id);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/so_customer_detail")
    public ResponseEntity<?> so_customer_detail(@RequestParam("sap_api_url") String sap_api_url, @RequestParam("sap_customer_id") String sap_customer_id){
        log.info(">>>>> :: Rest request to [so_customer_detail] - RequestParams (sap_api_url, sap_customer_id) = ({},{})", sap_api_url, sap_customer_id);
        val result = saleOrderService.customer_so_detail(sap_api_url, sap_customer_id);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }


//    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/so_delete/{id}")
    public ResponseEntity<?> so_delete(@PathVariable("id") String po_number){
        log.info(">>>>> :: Rest request to [so_delete] - RequestParams (po_number) = ({})", po_number);
        val result = saleOrderService.so_delete(po_number);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }




    // ***** * ***** * ***** * ***** * *****
//    @PreAuthorize("isAuthenticated()")
//    @PostMapping("/so_create")
//    public ResponseEntity<?> so_create(@RequestBody SaleOrderCreateRequestDTO dto){
//        log.info(">>>>> Rest request to create Sale Order >>>>> : {}", dto);
//        val result = saleOrderService.so_create(dto);
//        return new ResponseEntity<>(result.get(), HttpStatus.OK);
//
//    }
    @PostMapping("/so_create")
    public ResponseEntity<?> so_create(@RequestBody JsonNode dto, @RequestParam("sap_api_url") String sap_api_url) {
        log.info(">>>>> :: Rest request to [so_create] - RequestBody(dto) = ({}) - RequestParam(sap_api_url) = ({})", dto, sap_api_url);
        val result = saleOrderService.so_create(dto, sap_api_url);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }


    @PreAuthorize("isAuthenticated()")
    @PutMapping("/so_update")
    public ResponseEntity<?> so_update(@RequestBody @Valid SaleOrderUpdateRequestDTO dto){
        log.info(">>>>> Rest request to update Sale Order >>>>> : {}", dto);
        val result = saleOrderService.so_update(dto);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }



//    @PreAuthorize("isAuthenticated()")
    @PostMapping("/production_order")
    public ResponseEntity<?> production_order(@RequestBody @Valid List<ProductionOrderRequestDTO> dto){
        val result = saleOrderService.production_order(dto);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }



}
