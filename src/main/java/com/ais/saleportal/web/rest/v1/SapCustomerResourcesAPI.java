package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.SapCustomerCreateRequestDTO;
import com.ais.saleportal.service.endservice.SapCustomerService;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SapCustomerResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private SapCustomerService sapCustomerService;

    @PostMapping("/sap/ssi/sap_customer:create")// this api used for case sap backend want to push customer data to database
    public ResponseEntity<?> create(@RequestBody @Valid SapCustomerCreateRequestDTO dto){
        logger.info(">>>>> Rest request to create Sap Customer >>>>> : {}", dto);
        val result = sapCustomerService.create(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Create Sap Customer success", 200, "Create Sap Customer failure", 500),
            result != null ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
    
}
