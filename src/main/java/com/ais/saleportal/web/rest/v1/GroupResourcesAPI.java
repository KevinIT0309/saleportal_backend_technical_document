package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.AssignmentUserGroupRequestDTO;
import com.ais.saleportal.dto.request.GroupCreateRequestDTO;
import com.ais.saleportal.service.endservice.GroupWebService;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
public class GroupResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private GroupWebService groupWebService;

    @GetMapping("/group:list")
    public ResponseEntity<?> list(){
        logger.info(">>>>> Rest request to retrieve group >>>>>");
        val result = groupWebService.list();
        return ResponseEntityUtils.processList(result);
    }


    @PostMapping("/group:create")
    public ResponseEntity<?> create(@RequestBody @Valid GroupCreateRequestDTO dto) throws Throwable {
        logger.info(">>>>> Rest request to create group >>>>> : {}", dto);
        val result = groupWebService.create(dto);
        return ResponseEntityUtils.processTry(result);
    }

    @PutMapping("/group:assign-user")
    public ResponseEntity<?> assignUser(@RequestBody @Valid AssignmentUserGroupRequestDTO dto) throws Throwable {
        logger.info(">>>>> Rest request to assign user to group >>>>> : {}", dto);
        val result = groupWebService.assignUserGroup(dto);
        return ResponseEntityUtils.processTry(result);
    }

//    @PutMapping("/group:unassign-user")
//    public ResponseEntity<?> un_assign_user(@RequestBody @Valid AssignmentUserGroupRequestDTO dto) throws Throwable {
//        logger.info(">>>>> Rest request to un assign user to group >>>>> : {}", dto);
//        val result = groupWebService.unassignUserGroup(dto);
//        return ResponseEntityUtils.processTry(result);
//    }

    @PutMapping("/group:delete")
    public ResponseEntity<?> delete(@RequestParam("id") Long id) throws Throwable {
        logger.info(">>>>> Rest request to delete group with id >>>>> : {}", id);
        val result = groupWebService.deleteGroup(id);
        return ResponseEntityUtils.processTryBoolean(result);
    }



}
