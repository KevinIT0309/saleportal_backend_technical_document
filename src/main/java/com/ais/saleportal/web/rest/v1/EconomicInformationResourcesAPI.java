package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.EconomicRequestDTO;
import com.ais.saleportal.service.endservice.EconomicInformationService;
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
public class EconomicInformationResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private EconomicInformationService economicInformationService;


    // Close this api, replace by two sap api above
//    @PreAuthorize("hasRole('SALE_ADMIN') or hasRole('SALE_PERSON') or hasRole('IT_ADMIN')")
//    @PostMapping("/economic_information")
//    public ResponseEntity<?> economic_information(
//            @RequestParam("sap_api_name") String sap_api_name,
//            @RequestBody @Valid EconomicRequestDTO dto){
//
//        logger.info(">>>>> :: Rest request to [economic_information]");
//        logger.info(">>>>> :: RequestParams (sap_api_name) = ({})", sap_api_name);
//        logger.info(">>>>> :: RequestBody (EconomicRequestDTO) = ({})", dto.toString());
//        val result = economicInformationService.retrieveEconomicInformation(dto);
//        return new ResponseEntity<>(
//            RestResponseUtils.create(result,"Retrieve economic information success", 200,
//            "Retrieve economic information failure", 500),
//            result.isSuccess() ? HttpStatus.OK : HttpStatus.UNAUTHORIZED
//        );
//    }

    @PreAuthorize("hasRole('SALE_ADMIN') or hasRole('SALE_PERSON') or hasRole('IT_ADMIN')")
    @GetMapping("/sap/customer_credit_limit")
    public ResponseEntity<?> customer_credit_limit(
        @RequestParam("sap_api_url") String sap_api_url){

        logger.info(">>>>> :: Rest request to [customer_credit_limit] - RequestParams (sap_api_url) = ({})", sap_api_url);
        val result = economicInformationService.retrieveCreditLimit(sap_api_url);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('SALE_ADMIN') or hasRole('SALE_PERSON') or hasRole('IT_ADMIN')")
    @GetMapping("/sap/customer_debt_ratio")
    public ResponseEntity<?> customer_debt_ratio(
        @RequestParam("sap_api_url") String sap_api_url){

        logger.info(">>>>> :: Rest request to [customer_debt_ratio] - RequestParams (sap_api_url) = ({})", sap_api_url);
        val result = economicInformationService.retrieveDebtRatio(sap_api_url);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

}
