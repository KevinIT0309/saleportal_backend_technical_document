package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.F4HelpPossibleEntryCreateRequestDTO;
import com.ais.saleportal.service.endservice.MasterSettingService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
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
@RequestMapping("/api/v1/setting/")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("isAuthenticated()")
public class MasterSettingResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MasterSettingService masterSettingService;

    @PreAuthorize("hasRole('IT_ADMIN')")
    @GetMapping("/master:list-f4-help")
    public ResponseEntity<?> listF4HelpField(){
        logger.info(">>>>> Rest request to retrieve f4 help");
        val res = masterSettingService.listF4Help();
        return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
    }

//    @PreAuthorize("hasRole('IT_ADMIN')")
//    @GetMapping("/master:list-f4-help-entry")
//    public ResponseEntity<?> listF4HelpEntry(){
//        logger.info(">>>>> Rest request to retrieve f4 help entry");
//        val result = masterSettingService.listF4HelpEntry();
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch list of f4 help entry success", 200), HttpStatus.OK
//        );
//    }

    @PreAuthorize("hasRole('IT_ADMIN')")
    @PutMapping("/master:delete-f4-field")
    public ResponseEntity<?> deleteF4HelpField(@RequestParam("id") Long id) throws Throwable {
        logger.info(">>>>> Rest request to delete f4 help field >>>>> : {}", id);
        val result = masterSettingService.deleteF4HelpField(id);
        return ResponseEntityUtils.processTryBoolean(result);
    }

    @PreAuthorize("hasRole('IT_ADMIN')")
    @PutMapping("/master:delete-f4-entry")
    public ResponseEntity<?> createF4HelpEntry(@RequestParam("id") Long id) throws Throwable {
        logger.info(">>>>> Rest request to delete f4 help entry >>>>> : {} ", id);
        val result = masterSettingService.deleteF4HelpPossibleEntry(id);
        return ResponseEntityUtils.processTry(result);
    }

    @PreAuthorize("hasRole('IT_ADMIN')")
    @PostMapping("/master:create-f4-entry")
    public ResponseEntity<?> createF4HelpEntry(@RequestBody @Valid F4HelpPossibleEntryCreateRequestDTO dto) throws Throwable {
        logger.info(">>>>> Rest request to create f4 help field >>>>> : {}", dto);
        return ResponseEntityUtils.processTry(masterSettingService.create(dto));
    }

}
