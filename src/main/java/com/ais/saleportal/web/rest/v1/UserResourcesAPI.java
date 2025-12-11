package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.domain.SapCustomer;
import com.ais.saleportal.domain.enumeration.*;
import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.CustomerUpdateRequestDTO;
import com.ais.saleportal.dto.request.UserExternalUpdateRequestDTO;
import com.ais.saleportal.dto.request.UserInternalUpdateRequestDTO;
import com.ais.saleportal.service.endservice.CustomerService;
import com.ais.saleportal.service.endservice.SapCustomerService;
import com.ais.saleportal.service.endservice.UserService;
import com.ais.saleportal.service.endservice.UserWebService;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("isAuthenticated()")
public class UserResourcesAPI {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private UserService userService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private SapCustomerService sapCustomerService;

    @GetMapping("/sap/customer_dashboard")
    public ResponseEntity<?> customer_dashboard(
            @RequestParam("sap_api_url") String sap_api_url,
            @RequestParam("sap_customer_id") String sap_customer_id){

        logger.info(">>>>> :: Rest request to [customer_dashboard]");
        logger.info(">>>>> :: RequestParams (sap_api_url, sap_customer_id) = ({}, {})", sap_api_url, sap_customer_id);
        val result = customerService.customer_dashboard(sap_api_url, sap_customer_id);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Retrieve customer dashboard success", 200,
            "Retrieve customer dashboard failure", 500),
            HttpStatus.OK
        );
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getOne(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to get user by id >>>>> : {}", id);
        val result = userService.getOne(id);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Get user success", 200,
            "Get user failure", 500),
            HttpStatus.OK
        );
    }

    @PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
    @GetMapping("/user:list")
    public ResponseEntity<?> list(){
        val result = userService.list();
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Fetch list of users success", 200), HttpStatus.OK
        );
    }

    @GetMapping("/sap/user/list")
    public ResponseEntity<?> listUser(){
        val result = userService.list();
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Fetch list of users success", 200), HttpStatus.OK
        );
    }

    @PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
    @GetMapping("/customer:list")
    public ResponseEntity<?> list_customer(){
        val result = userService.list_customer();
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Fetch list of customer success", 200), HttpStatus.OK
        );
    }


    @PreAuthorize("hasRole('IT_ADMIN')")
    @PutMapping("/user:update_internal")
    public ResponseEntity<?> update_internal(@RequestBody @Valid UserInternalUpdateRequestDTO dto){
        logger.info(">>>>> Rest request to update internal user >>>>> : {}", dto);
        val result = userService.update_internal(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Update internal user success", 200,
            "Update internal user failure", 500),
            HttpStatus.OK
        );
    }

    @PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
    @PutMapping("/user:update_external")
    public ResponseEntity<?> update_external(@RequestBody @Valid UserExternalUpdateRequestDTO dto){
        logger.info(">>>>> Rest request to update external user >>>>> : {}", dto);
        val result = userService.update_external(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Update external user success", 200,
            "Update external user failure", 500),
            HttpStatus.OK
        );
    }


    @PreAuthorize("hasRole('IT_ADMIN')")
    @DeleteMapping("/user:delete/{id}")
    public ResponseEntity<?> delete_user(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to delete user >>>>> : {}", id);
        val result = userService.delete_user(id);
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Delete user success", 200,
                        "Delete user failure", 500),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/sap/user/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") Long id){
        logger.info(">>>>> Rest request to delete user >>>>> : {}", id);
        val result = userService.delete_user(id);
        return new ResponseEntity<>(
                RestResponseUtils.create(result,"Delete user success", 200,
                        "Delete user failure", 500),
                HttpStatus.OK
        );
    }

    @PutMapping("/customer_update_profile")
    public ResponseEntity<?> update_external(@RequestBody @Valid CustomerUpdateRequestDTO dto){
        logger.info(">>>>> Rest request to update customer info >>>>> : {}", dto);
        val result = userService.update_customer(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Update customer user success", 200, "Update customer user failure", 500),
            HttpStatus.OK
        );
    }


    @PreAuthorize("hasRole('IT_ADMIN') or hasRole('SALE_ADMIN') or hasRole('SALE_PERSON')")
    @GetMapping("/user:list_constant_process")
    public ResponseEntity<?> list_constant_process(){
        logger.info(">>>>> Rest request to retrieve constant user  setup >>>>> ");

        Map<String, Collection> constant_user_management = new HashMap<>();

        List<Enum> enumValues_userStatus = Arrays.asList(UserStatus.values());
        List<Enum> enumValues_userType = Arrays.asList(UserType.values());
        List<Enum> enumValues_page = Arrays.asList(Page.values());
        List<Enum> enumValues_language = Arrays.asList(Language.values());
        List<Enum> enumValues_roles = Arrays.asList(RoleName.values());
        List<SapCustomer> sapCustomers = sapCustomerService.list();
        // assign value
        constant_user_management.put("UserStatus", enumValues_userStatus);
        constant_user_management.put("UserType", enumValues_userType);
        constant_user_management.put("Page", enumValues_page);
        constant_user_management.put("Language", enumValues_language);
        constant_user_management.put("RoleName", enumValues_roles);
        constant_user_management.put("SapCustomer", sapCustomers);

        return new ResponseEntity<>(constant_user_management, HttpStatus.OK);
    }




}
