package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.NotificationCreateRequestDTO;
import com.ais.saleportal.service.endservice.NotificationService;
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
@PreAuthorize("isAuthenticated()")
public class NotificationResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/sap/ssi/notification:create")
    public ResponseEntity<?> create(@RequestBody @Valid NotificationCreateRequestDTO dto){
        logger.info(">>>>> Rest request to create notification >>>>> : {}", dto);
        val result = notificationService.create(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Create notification success", 200,
                    "Create notification failure", 500),
            result != null ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }


    @GetMapping("/notification/{id}")
    public ResponseEntity<?> getOne(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to get notification by id >>>>> : {}", id);
        val result = notificationService.getOne(id);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Get notification success", 200,
                    "Get notification failure", 500),
            result.isSuccess() ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @PutMapping("/notification:setRead/{id}")
    public ResponseEntity<?> setRead(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to set is read notification >>>>> id : {}", id);
        val result = notificationService.setRead(id);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Set read notification success", 200,
                    "Set read notification failure", 500),
            result != null ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @DeleteMapping("/notification:delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to delete notification >>>>> : {}", id);
        val result = notificationService.delete(id);
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Delete notification success", 200,
                        "Delete notification failure", 500),
                result.isSuccess() ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

}
