package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.service.manager.SapManagementService;
import com.ais.saleportal.web.rest.dto.SapApiRequest;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
@Slf4j
public class SapResourceAPI {

    @Autowired
    private SapManagementService sapManagementService;

    @GetMapping("/sap_api_get")
    public ResponseEntity<?> sap_api_get(@RequestParam("sap_api_url") String sap_api_url){

        log.info(">>>>> :: Rest request GET to [sap_api_get] - RequestParams (sap_api_url) = ({})", sap_api_url);
        val result = sapManagementService.sapApiGet(sap_api_url);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }


    @PostMapping("/sap_api_get")
    public ResponseEntity<?> sap_api_get(@RequestBody SapApiRequest request) {

        log.info(">>>>> :: Rest request POST to [sap_api_get] - RequestBody (sap_api_url) = ({})", request.toString());

        String sapApiUrl = request.getSap_api_url();

        if (sapApiUrl == null || sapApiUrl.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Missing or empty sap_api_url");
        }

        val result = sapManagementService.sapApiGet(sapApiUrl);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

    @PostMapping("/sap_api_post")
    public ResponseEntity<?> sap_api_post(@RequestParam("sap_api_url") String sapApiUrl
          , @RequestBody Object requestBody) {

        log.info(">>>>> :: Rest request POST to [sap_api_post] - RequestBody (sap_api_url) = ({})", sapApiUrl);

        if (sapApiUrl == null || sapApiUrl.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Missing or empty sap_api_url");
        }

        val result = sapManagementService.sapApiPost(sapApiUrl, requestBody);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

}
