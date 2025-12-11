package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.configuration.SapAuthProperties;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.UserType;
import com.ais.saleportal.dto.enumeration.SaleOrderStatus;
import com.ais.saleportal.dto.request.ProductionOrderRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderCreateRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderUpdateRequestDTO;
import com.ais.saleportal.dto.response.*;
import com.ais.saleportal.repository.SapCustomerRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.MaterialImageManagement;
import com.ais.saleportal.service.manager.SaleOrderManagement;
import com.ais.saleportal.service.sapdto.Empty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vavr.control.Try;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
@Slf4j
public class SaleOrderManagementImpl implements SaleOrderManagement {

  private final String SAP_ROOT_URL;

  private final RestTemplate restTemplate;
  private final SapAuthProperties authProperties;
  private final SapCustomerRepository sapCustomerRepository;
  private final UserRepository userRepository;
  private final MaterialImageManagement materialImageManagement;// use for attach material image in so_detail

  private final String sapUrl;
  private final String sapUrl1;
  private final String client;
  private final String URL_SAP_SO;
  private final String URL_SAP_SO_DETAIL;
  private final String URL_SAP_PRODUCTION_ORDER;


  public SaleOrderManagementImpl(
          @Value("${sap.url}") String sapUrl,
          @Value("${sap.url1}") String sapUrl1,
          @Value("${sap.client}") String client,
          RestTemplate restTemplate,
          SapAuthProperties authProperties,
          UserRepository userRepository,
          SapCustomerRepository sapCustomerRepository,
          MaterialImageManagement materialImageManagement) {

    this.sapUrl = sapUrl;
    this.sapUrl1 = sapUrl1;
    this.client = client;
    this.restTemplate = restTemplate;
    this.authProperties = authProperties;
    this.userRepository = userRepository;
    this.sapCustomerRepository = sapCustomerRepository;
    this.materialImageManagement = materialImageManagement;

    this.URL_SAP_SO = sapUrl1 + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json";
    this.URL_SAP_SO_DETAIL = sapUrl1 + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader";
    this.URL_SAP_PRODUCTION_ORDER = sapUrl1 + "zalp_get_inf_pr?sap-client=";

    this.SAP_ROOT_URL = sapUrl;
    log.info(":: Initial bean <SaleOrder> completed");
  }

//  @Override
//  public Try<Object> list() {
//
//    log.info("== Retrieve List Sale Order ==");
//    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//    System.out.println(">>> Username: " + userDetails.getUsername());
//    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
//
//    val user = userRepository.findByUsername(userDetails.getUsername());
//    if (!user.isDefined()) {
//      return null;
//    }
//    String FINAL_URL = URL_SAP_SO;
//    if (user.get().getUserType().equals(UserType.EXTERNAL_USER)) {// Retrieve sale order with filter
//      String sap_customer_id = user.get().getSapCustomerId();
//      FINAL_URL += "&$filter=Customer eq " + "'" + sap_customer_id + "'";
//    }
//
//    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(false)), Map.class);
//    Optional<Object> sapData = SapDataExtractor.extractSapEntry_(response);
//    return Try.success(sapData.get());
//  }

  @Override
  public Try<Object> customer_so(String sap_api_url, String sap_customer_id) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val current_user = userRepository.findByUsername(userDetails.getUsername());

    if (!current_user.isDefined()) {
      log.info("Not Found user with username = {}", userDetails.getUsername());
      return Try.of(null);// Not found user with username
    }
    if (current_user.get().getUserType().equals(UserType.EXTERNAL_USER)) {
      if (!current_user.get().getSapCustomerId().equals(sap_customer_id)) {
        log.info("Don't have right to read SO of other customer");
        return Try.of(null); // deny when read to SO list of other customer
      }
    }

//    List<User> userCustomers = userRepository.findAllBySapCustomerId(sap_customer_id);
//    if (userCustomers.isEmpty()) {
//      log.info("Not found any user customer match with sap customer id = {}", sap_customer_id);
//      return null;
//    }

//    String FINAL_URL = URL_SAP_SO + "&$filter=Customer eq " + "'" + sap_customer_id + "'";
    String FINAL_URL = SAP_ROOT_URL + sap_api_url;
    log.info("Final URL: {}", FINAL_URL);
    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL,
                    HttpMethod.GET,
                    new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(false)),
                    Map.class);

    Object sapData = response.getBody();
    return Try.success(sapData);

  }

  @Override
  public Try<Object> customer_so_detail(String sap_api_url, String sap_customer_id) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val current_user = userRepository.findByUsername(userDetails.getUsername());

    if (!current_user.isDefined()) {
      log.info("Not Found user with username = {}", userDetails.getUsername());
      return Try.of(null);// Not found user with username
    }

    String FINAL_URL = SAP_ROOT_URL + sap_api_url;
    log.info("Final URL: {}", FINAL_URL);
    
    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(false)), Map.class);
    Object sapData = response.getBody();
    return Try.success(sapData);
   
//    Optional<Object> sapData = SapDataExtractor.extractSapEntry_(response);
//    return Try.success(sapData.get());
    //    String FINAL_URL = URL_SAP_SO_DETAIL + "('" + so_number + "')?$expand=Items&$format=json";
//    Optional<List<Map<String, Object>>> saleOrder = SapDataExtractor.extractSapResults(response);
//    if (saleOrder.isPresent() && !saleOrder.get().isEmpty()) {
//      return Try.success(saleOrder.get()); // or return whole list depending on use case
//    } else {
//      return Try.failure(new RuntimeException("No data found from SAP"));
//    }
  }





  @Override
  public Try<Object> so_delete(String po_number) {

//    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//    System.out.println(">>> Username: " + userDetails.getUsername());
//    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
//
//    val current_user = userRepository.findByUsername(userDetails.getUsername());
//
//    if (!current_user.isDefined()) {
//      log.info("Not Found user with username = {}", userDetails.getUsername());
//      return null;
//    }

//    // get so by so number
//    SaleOrderDetail.Data data = null;
//    String FINAL_URL = URL_SAP_SO_DETAIL + "('" + so_number + "')?$expand=Items&$format=json";
//    ResponseEntity<SaleOrderDetail> result = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(false)), SaleOrderDetail.class);
//    log.info(">> Status code = {}", result.getStatusCodeValue());
//    if (result.getStatusCodeValue() == 200) {
//      log.info("Data: {}", Objects.requireNonNull(result.getBody()).getD().toString());
//      data = result.getBody().getD();
//      if (!data.getOrderNumber().equals(so_number)) {
//        return Try.failure(new Exception("Not found Sale Order with so_number = {}" + so_number));
//      }
//      if (!data.getStatus().equals("10") && !data.getStatus().equals("60")) {
//        return Try.failure(new Exception("Status of this Sale Order not allow to delete"));
//      }
//    }

//    // Step 1: Get CSRF TOKEN
//    String csrf_token = "";
//    StringBuffer cookie = new StringBuffer("");
//    String URL_RETRIEVE_CSRF_TOKEN = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json&$filter=Customer eq " + "'" + sap_customer_id + "'";
//    log.info("Final URL: {}", URL_RETRIEVE_CSRF_TOKEN);
//
//    ResponseEntity<Empty> result_ = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(true)), Empty.class);
//    if (result_.getStatusCodeValue() == 200) {
//      csrf_token = result_.getHeaders().getFirst("x-csrf-token");
//      List<String> list = result_.getHeaders().get("set-cookie");
//      for (String x : list) {
//        cookie.append(x).append(";");
//      }
//      log.info("=====> CSRF token value = {} and cookie = {}", csrf_token, cookie);
//    }
//
//
//    String FINAL_URL = SAP_ROOT_URL + sap_api_url;
//    log.info("Final URL: {}", FINAL_URL);
//    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.DELETE, new HttpEntity<>(authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), Map.class);
//    Object sapData = response.getBody();
//    return Try.success(sapData);

//    String URL_DELETE_SO = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader('" + so_number + "')";
//    log.info("URL_DELETE_SO = {}", URL_DELETE_SO);
//    ResponseEntity<String> response_delete_so = restTemplate.exchange(URL_DELETE_SO, HttpMethod.DELETE, new HttpEntity<>(authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), String.class);
//    log.info(">> Status code = {}", response_delete_so.getStatusCodeValue());
//    if (response_delete_so.getStatusCodeValue() == 204) {
//      return Try.success(true);
//    }
//    return Try.failure(new Exception("Failure when delete Sale Order"));

    String csrf_token = "";
    StringBuffer cookie = new StringBuffer();
    String URL_RETRIEVE_CSRF_TOKEN = authProperties.getSAP_URL_1() + SapAuthProperties.URL_SAP_SO;
    log.info("URL_RETRIEVE_CSRF_TOKEN: {}", URL_RETRIEVE_CSRF_TOKEN);
    ResponseEntity<Empty> result_ = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET
            , new HttpEntity<>(authProperties.getHeadersFetch(true)), Empty.class);

    if (result_.getStatusCodeValue() == 200) {
      csrf_token = result_.getHeaders().getFirst("x-csrf-token");
      java.util.List<String> list = result_.getHeaders().get("set-cookie");
      for (String x : list) {
        cookie.append(x).append(";");
      }
      log.info("=====> CSRF token value = {} and cookie = {}", csrf_token, cookie);
    }

    String URL_DELETE_SO = URL_SAP_SO_DETAIL + "('" + po_number + "')";
    log.info("URL_DELETE_SO: {}", URL_DELETE_SO);
    ResponseEntity<String> response_delete_so = restTemplate.exchange(URL_DELETE_SO, HttpMethod.DELETE, new HttpEntity<>(authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), String.class);
    log.info(">> Status code = {}", response_delete_so);
    if (response_delete_so.getStatusCodeValue() == 204) {
      return Try.success(true);
    }
    return Try.failure(new Exception("Failure when delete Sale Order"));

  }







//  @Override
//  public Try<Object> so_create(SaleOrderCreateRequestDTO dto) {
//
//    //check validation of data
//    if (dto.getItems().size() < 1) {
//      return Try.failure(new Exception("Yêu cầu có sản phẩm trên đơn đặt hàng"));
//    }
//
//    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//    System.out.println(">>> Username: " + userDetails.getUsername());
//    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
//
//    val current_user = userRepository.findByUsername(userDetails.getUsername());
//
//    if (!current_user.isDefined()) {
//      log.info("Not Found user with username = {}", userDetails.getUsername());
//      return null;
//    }
//    // Put role value of current user
//        /*
//        *CU -> Customer
//        SP -> Sale Person
//        SA -> Sale Admin
//         */
//    String Role = current_user.get().getRoles().stream().findFirst().get().getRoleName().name();
//    if (current_user.get().getUserType().equals(UserType.EXTERNAL_USER)) {
//      dto.setRole("CU");
//    } else {
//      if (Role.equals("ROLE_SALE_ADMIN")) {
//        dto.setRole("SA");
//      } else if (Role.equals("ROLE_SALE_PERSON")) {
//        dto.setRole("SP");
//      }
//    }
//
//    // Step 1: Get CSRF TOKEN
//    String csrf_token = "";
//    StringBuffer cookie = new StringBuffer("");
//    String URL_RETRIEVE_CSRF_TOKEN = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json&$filter=Customer eq " + "'" + dto.getCustomer() + "'";
//
//    log.info("Final URL: {}", URL_RETRIEVE_CSRF_TOKEN);
//
//    ResponseEntity<Empty> result = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(true)), Empty.class);
//    if (result.getStatusCodeValue() == 200) {
//      csrf_token = result.getHeaders().getFirst("x-csrf-token");
//      List<String> list = result.getHeaders().get("set-cookie");
//      for (String x : list) {
//        cookie.append(x).append(";");
//      }
//      log.info("=====> CSRF token value = {F} and cookie = {}", csrf_token, cookie);
//    }
//
//    // Step 2: Validating
//    log.info("User Portal ID = {}", dto.getFeUserId());
//    Optional<User> user_portal = userRepository.findById(Long.valueOf(dto.getFeUserId()));
//    if (user_portal.isEmpty()) {
//      return Try.failure(new Exception("Not found Portal user with FE-id = " + dto.getFeUserId()));
//    }
//
//    if (dto.getStatus().equals("10")) {
//      if (dto.getOrderNumber() != null && !dto.getOrderNumber().equals("")) {
//        return Try.failure(new Exception("Not require order number with status = 10"));
//      }
//    }
//    if (dto.getStatus().equals("20")) {
//      if (dto.getOrderNumber() == null) {
//        assert false;
//        if (dto.getOrderNumber().equals("")) {
//          return Try.failure(new Exception("Require order number with status = 20"));
//        }
//      }
//    }
//
//    // map value again ---
//    log.info("Order Date = {}", dto.getOrderDate());
//    log.info("Delivery Date = {}", dto.getDeliveryDate());
//    log.info("Created Date = {}", dto.getCreatedDate());
//    log.info("Changed Date = {}", dto.getChangedDate());
//    log.info("Final Body request create SO: {}", dto);
//
//    String URL_CREATE_SO = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader";
//    log.info("URL CREATE SO = {}", URL_CREATE_SO);
//    ResponseEntity<Map> response = restTemplate.exchange(URL_CREATE_SO, HttpMethod.POST, new HttpEntity<>(dto, authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), Map.class);
//
//    Object sapData = response.getBody();
//    return Try.success(sapData);
//  }



  @Override
  public Try<Object> so_create(JsonNode dto, String sap_api_url) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val current_user = userRepository.findByUsername(userDetails.getUsername());

    if (!current_user.isDefined()) {
      log.info("Not Found user with username = {}", userDetails.getUsername());
      return null;
    }

    // Step 1: Get CSRF TOKEN
    String csrf_token = "";
    StringBuffer cookie = new StringBuffer("");
    String URL_RETRIEVE_CSRF_TOKEN = SAP_ROOT_URL + "ZALP_SALES_ORDER_SRV/SOHeader?$format=json&$filter=Customer eq " + "'" + current_user.get().getSapCustomerId() + "'";
    log.info("URL_RETRIEVE_CSRF_TOKEN: {}", URL_RETRIEVE_CSRF_TOKEN);

    ResponseEntity<Empty> result = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(true)), Empty.class);
    if (result.getStatusCodeValue() == 200) {
      log.info(":: result = {}", result.getBody());
      csrf_token = result.getHeaders().getFirst("x-csrf-token");
      List<String> list = result.getHeaders().get("set-cookie");
      for (String x : list) {
        cookie.append(x).append(";");
      }
    }

    String FINAL_URL = SAP_ROOT_URL + sap_api_url;
    log.info("Final URL: {}", FINAL_URL);
//    Object dataPost = dto;
    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.POST, new HttpEntity<>(dto, authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), Map.class);
    Object sapData = response.getBody();
    log.info(":: sapData: {}", sapData);
    return Try.success(sapData);
  }















  @Override
  public Try<Object> so_update(SaleOrderUpdateRequestDTO dto) {

    // Step Validating
    //check validation of data
    if (dto.getSaleOrderUpdateBody().getItems().size() < 1) {
      return Try.failure(new Exception("Require exist items in your order"));
    }
    log.info("User Portal ID = {}", dto.getSaleOrderUpdateBody().getFeUserId());
    Optional<User> user_portal = userRepository.findById(Long.valueOf(dto.getSaleOrderUpdateBody().getFeUserId()));
    if (!user_portal.isPresent()) {
      return Try.failure(new Exception("Not found Portal user with FE-id = " + dto.getSaleOrderUpdateBody().getFeUserId()));
    }

    if (!dto.getSaleOrderUpdateBody().getStatus().equals("10") && !dto.getSaleOrderUpdateBody().getStatus().equals("60")) {
      if (!dto.getSubmit()) {
        if (!dto.getSaleOrderUpdateBody().getStatus().equals("20")) {
          return Try.failure(new Exception("Status not allow to update"));
        }
      } else {
        log.info("========= Submitting sale order : {}", dto.getSaleOrderUpdateBody().getOrderNumber());
      }
    }

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val current_user = userRepository.findByUsername(userDetails.getUsername());

    if (!current_user.isDefined()) {
      log.info("Not Found user with username = {}", userDetails.getUsername());
      return null;
    }

    // Step 1: Get CSRF TOKEN
    String csrf_token = "";
    StringBuffer cookie = new StringBuffer("");
    String URL_RETRIEVE_CSRF_TOKEN = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json&$filter=Customer eq " + "'" + dto.getSaleOrderUpdateBody().getCustomer() + "'";
    log.info("Final URL: {}", URL_RETRIEVE_CSRF_TOKEN);

    ResponseEntity<Empty> result = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(true)), Empty.class);
    if (result.getStatusCodeValue() == 200) {
      csrf_token = result.getHeaders().getFirst("x-csrf-token");
      List<String> list = result.getHeaders().get("set-cookie");
      for (String x : list) {
        cookie.append(x).append(";");
      }
      log.info("=====> CSRF token value = {} and cookie = {}", csrf_token, cookie);
    }

    String URL_UPDATE_SO = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader";
    log.info("URL UPDATE SO = {}", URL_UPDATE_SO);
    ResponseEntity<Map> response = restTemplate.exchange(URL_UPDATE_SO, HttpMethod.POST, new HttpEntity<>(dto.getSaleOrderUpdateBody(), authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString())), Map.class);

    Object sapData = response.getBody();
    return Try.success(sapData);
//    Optional<List<Map<String, Object>>> updatedSaleOrder = SapDataExtractor.extractSapResults(response);
//    if (updatedSaleOrder.isPresent() && !updatedSaleOrder.get().isEmpty()) {
//      return Try.success(updatedSaleOrder.get()); // or return whole list depending on use case
//    } else {
//      return Try.failure(new RuntimeException("No data found from SAP"));
//    }
  }



  @Override
  public Try<Object> production_order(List<ProductionOrderRequestDTO> dto) {

//    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//    System.out.println(">>> Username: " + userDetails.getUsername());
//    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
//
//    val user = userRepository.findByUsername(userDetails.getUsername());
//    if (!user.isDefined()) {
//      return null;
//    }

    // Step 1: Get CSRF TOKEN
    String csrf_token = "";
    StringBuffer cookie = new StringBuffer();
    String URL_RETRIEVE_CSRF_TOKEN = URL_SAP_SO;
    log.info("Final URL: {}", URL_RETRIEVE_CSRF_TOKEN);

    ResponseEntity<Empty> result_ = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(authProperties.getHeadersFetchSaleOrder(true)), Empty.class);
    if (result_.getStatusCodeValue() == 200) {
      csrf_token = result_.getHeaders().getFirst("x-csrf-token");
      List<String> list = result_.getHeaders().get("set-cookie");
      for (String x : list) {
        cookie.append(x).append(";");
      }
      log.info("=====> CSRF token value = {} and cookie = {}", csrf_token, cookie);
    }

    String FINAL_URL = URL_SAP_PRODUCTION_ORDER + client;
    log.info(":: FINAL_URL = {}", FINAL_URL);

    HttpEntity<List<ProductionOrderRequestDTO>> requestEntity = new HttpEntity<>(dto, authProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString()));

    // Use exchange method with GET and the request entity
    ResponseEntity<String> response = restTemplate.exchange(FINAL_URL, HttpMethod.POST, requestEntity, String.class);

    try {
      String body = response.getBody();
      ObjectMapper objectMapper = new ObjectMapper();
      List<ProductionOrderResponseDTO> sapData = objectMapper.readValue(
              body, new TypeReference<>() {
              });
      return Try.success(sapData);
    } catch (JsonProcessingException e) {
      log.error("Error parsing JSON response: {}", e.getMessage());
      throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error parsing response");
    }



//    Optional<List<Map<String, Object>>> productionSaleOrder = SapDataExtractor.extractSapResults(response);
//    return Try.success(productionSaleOrder.get());

//    log.info(">> Status code = {}", responseEntity.getStatusCodeValue());
//    log.info(">> Response body = {}", responseEntity.getBody());
//    if (responseEntity.getStatusCode() == HttpStatus.OK) {
//
//      try {
//        ObjectMapper objectMapper = new ObjectMapper();
//        List<ProductionOrder> productionOrders = objectMapper.readValue(
//          responseEntity.getBody(),
//          new TypeReference<List<ProductionOrder>>() {}
//        );
//
//        // Convert ProductionOrder list to ProductionOrderResponseDTO list
//        List<ProductionOrderResponseDTO> productionOrderResponseList = productionOrders.stream()
//                .map(prd_ord -> ProductionOrderResponseDTO.builder()
//                        .ORDER(prd_ord.getORDER())
//                        .MATERIAL(prd_ord.getMATERIAL())
//                        .SECTION(prd_ord.getSECTION())
//                        .PRODUCT_BRAND(prd_ord.getPRODUCT_BRAND())
//                        .DRAWING_DESCRIPTION(prd_ord.getDRAWING_DESCRIPTION())
//                        .NGAY_SAN_XUAT(prd_ord.getNGAY_SAN_XUAT())
//                        .THOI_HAN_BAO_HANH(prd_ord.getTHOI_HAN_BAO_HANH())
//                        .build())
//                .collect(Collectors.toList());
//
//        return productionOrderResponseList;
//      } catch (JsonProcessingException e) {
//        log.error("Error parsing JSON response: {}", e.getMessage());
//        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error parsing response");
//      }
//    }
//    else {
//      log.error("Received non-OK response: {}", responseEntity.getStatusCode());
//      throw new ResponseStatusException(responseEntity.getStatusCode(), "Error from external service");
//    }

  }












  // _____________________________________________________________
  private static SaleOrderStatus getReadableStatus(String status) {
    SaleOrderStatus ret = null;
    switch (status) {
      case "10":
        ret = SaleOrderStatus.UNSENT;
        break;
      case "20":
        ret = SaleOrderStatus.WAITING_FOR_CONFIRM;
        break;
      case "30":
        ret = SaleOrderStatus.CONFIRMED;
        break;
      case "40":
        ret = SaleOrderStatus.ON_DELIVERY;
        break;
      case "50":
        ret = SaleOrderStatus.COMPLETED;
        break;
      case "60":
        ret = SaleOrderStatus.REFUSE;
        break;
      case "70":
        ret = SaleOrderStatus.CANCELED;
        break;
    }

    return ret;
  }

}

