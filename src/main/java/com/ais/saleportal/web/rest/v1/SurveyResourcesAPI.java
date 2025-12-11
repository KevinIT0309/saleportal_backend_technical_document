package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.SaleOrderCreateRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderUpdateRequestDTO;
import com.ais.saleportal.dto.request.SurveyTransferDataDTO;
import com.ais.saleportal.service.endservice.SaleOrderService;
import com.ais.saleportal.service.endservice.SurveyService;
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
public class SurveyResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private SurveyService surveyService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/survey:list")
    public ResponseEntity<?> list(){
        val result = surveyService.list();
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Retrieve list of survey success", 200), HttpStatus.OK
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/survey:searchOne/{ma_dai_ly}")
    public ResponseEntity<?> searchOne(@PathVariable("ma_dai_ly") String ma_dai_ly){
        val result = surveyService.searchOne(ma_dai_ly);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Retrieve survey detail success", 200,
                    "Retrieve survey detail failure", 500),
            result.isSuccess() ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/survey:cud")
    public ResponseEntity<?> cud(@RequestBody @Valid SurveyTransferDataDTO dto){// cud = create update delete
//        val result = surveyService.create_update_delete(dto);
        String action = null;
        if (dto.getMODE().equalsIgnoreCase("I")){
            action = "Insert";
        }
        else if (dto.getMODE().equalsIgnoreCase("U")){
            action = "Update";
        }
        else if (dto.getMODE().equalsIgnoreCase("D")){
            action = "Delete";
        } else {
            action = "Unknown";
        }

        val result = surveyService.create_update_delete(dto);
        logger.info("Result CUD survey = {}", result.toString());
        return new ResponseEntity<>(
            RestResponseUtils.create(result, action + " success", 200,
            action + " failure", 500), HttpStatus.OK
        );
    }



}
