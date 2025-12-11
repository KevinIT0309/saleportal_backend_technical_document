package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.configuration.SapAuthProperties;
import com.ais.saleportal.domain.Material;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.UserType;
import com.ais.saleportal.dto.request.MaterialCreateOrUpdateRequestDTO;
import com.ais.saleportal.dto.request.MaterialDetailRequestDTO;
import com.ais.saleportal.dto.request.ObjectCodeMaterialRequestDTO;
import com.ais.saleportal.dto.request.RelatedMaterialRequestDTO;
import com.ais.saleportal.dto.response.MaterialDetailResponseDTO;
import com.ais.saleportal.dto.response.MaterialRelatedResponseDTO;
import com.ais.saleportal.dto.response.MaterialResponseDTO;
import com.ais.saleportal.dto.response.ObjectCodeMaterialResponseDTO;
import com.ais.saleportal.repository.MaterialRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.MaterialImageManagement;
import com.ais.saleportal.service.manager.MaterialManagement;
import com.ais.saleportal.service.sapdto.MaterialDetail;
import com.ais.saleportal.service.sapdto.MaterialObjectType;
import com.ais.saleportal.util.SapDataExtractor;
import io.vavr.control.Try;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.transaction.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class MaterialManagementImpl implements MaterialManagement {

  private final String SAP_ROOT_URL;

  private final RestTemplate restTemplate;
  private final SapAuthProperties authProperties;
  private final UserRepository userRepository;
  private final MaterialRepository materialRepository;
  private final MaterialImageManagement materialImageManagement;


  private static final String PLANT = "9999"; //default
  private final String URL_MATERIAL_DETAIL;
  private final String URL_MATERIAL_RELATED;
  private final String URL_MATERIAL_OBJECTCODE;
  private final String URL_MATERIAL_PROMOTED;
//  private final Logger logger = LoggerFactory.getLogger(this.getClass());


  public MaterialManagementImpl(
          @Value("${sap.url}") String sapUrl,
          RestTemplate restTemplate,
          SapAuthProperties authProperties,
          UserRepository userRepository,
          MaterialRepository materialRepository,
          MaterialImageManagement materialImageManagement) {

    this.restTemplate = restTemplate;
    this.authProperties = authProperties;

    this.userRepository = userRepository;
    this.materialRepository = materialRepository;
    this.materialImageManagement = materialImageManagement;

    this.URL_MATERIAL_DETAIL = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/Pricing?$format=json&$filter=";
    this.URL_MATERIAL_RELATED = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/RelatedMaterialSet?$format=json&$filter=";
    this.URL_MATERIAL_OBJECTCODE = sapUrl + "sap/opu/odata/SAP/ZREAD_MATERIALS_SRV/ObjectTypeSet?$format=json&$filter=";
    this.URL_MATERIAL_PROMOTED = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_PORTAL_SRV_01/PromoMatSet?$format=json";

    this.SAP_ROOT_URL = sapUrl;
    log.info(":: Initial bean <Material> completed");
  }

  @Override
  public List<MaterialResponseDTO> list() {
    return materialRepository.findAll().stream()
            .map(m -> new MaterialResponseDTO(m.getMaterialNumber(), m.getName(), null)).collect(Collectors.toList());
  }

  @Override
  public Try<Object> retrievePromoteList(String sap_api_url) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val user = userRepository.findByUsername(userDetails.getUsername());
    if (!user.isDefined()) {
      return null;
    }

    String FINAL_URL = SAP_ROOT_URL + sap_api_url;
    log.info("Final URL: {}", FINAL_URL);
    ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
    Object sapData = response.getBody();
    return Try.success(sapData);

  }

  @Override
  @Transactional
  public Try<Material> createOrUpdate(MaterialCreateOrUpdateRequestDTO dto) throws Exception {

    Optional<Material> material_db = materialRepository.findByMaterialNumber(dto.getMaterial_number());
    Material material_result = null;
    if (material_db.isPresent()) { // -> update
      log.info("material db data = {}", material_db.get());
      material_db.get().setName(dto.getName());
      material_db.get().setDescription(dto.getDescription());
      material_db.get().setUnitOfMeasure(dto.getUnit_measure());
      material_db.get().setNetWeight(dto.getNet_weight());
      material_db.get().setWeightUnit(dto.getWeight_unit());
      material_db.get().setGrossWeight(dto.getGross_weight());

      try {
        Material materialUpdated = materialRepository.save(material_db.get());
        log.info("material Updated data : {}", materialUpdated);
        material_result = material_db.get();
      } catch (Exception e) {
        throw new Exception("Failure when save material");
      }


    } else {
      log.info("--> Create new material");
      Material material = new Material(
              dto.getMaterial_number(),
              dto.getName(),
              dto.getDescription(),
              dto.getUnit_measure(),
              dto.getNet_weight(),
              dto.getWeight_unit(),
              dto.getGross_weight()
      );
      material.setCreatedBy("SAP_SYSTEM");
      material_result = material;

      try {
        Material materialSaved = materialRepository.save(material);
        log.info("material saved data : {}", materialSaved.toString());
      } catch (Exception e) {
        throw new Exception("Failure when save material");
      }
    }

    return Try.success(material_result);

  }

  @Override
  public Try<MaterialDetailResponseDTO> detail(MaterialDetailRequestDTO dto) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
    val user = userRepository.findByUsername(userDetails.getUsername());
    if (!user.isDefined()) {
      return Try.failure(new Exception("Not found user with username = " + userDetails.getUsername()));
    }

    /** params for filter **/
    String Customer;
    /** params for filter **/

    if (user.get().getUserType().equals(UserType.EXTERNAL_USER)) {
      Customer = user.get().getSapCustomerId();
    } else {
      if (dto.getSap_customer_id() == null || dto.getSap_customer_id().equals("")) {
        return Try.failure(new Exception("You're sale person -> need provide the customer for creating SO on behave"));
      }

      List<User> userCustomers = userRepository.findAllBySapCustomerId(dto.getSap_customer_id());
      if (userCustomers.size() < 1) {
        log.info("Not found any user customer match with sap customer id = {}", dto.getSap_customer_id());
        return null;
      }

      Customer = dto.getSap_customer_id();
    }

    String FINAL_URL_MATERIAL_DETAIL = URL_MATERIAL_DETAIL +
            "Customer eq " + "'" + Customer + "'" +
            " and Material eq " + "'" + dto.getMaterial() + "'" +
            " and UnitofMeasure eq " + "'" + dto.getUnitOfMeasure() + "'" +
            " and Quantity eq " + "'" + dto.getQuantity() + "'";
    log.info("Final URL = {}", FINAL_URL_MATERIAL_DETAIL);

    MaterialDetailResponseDTO materialDetailResponseDTO = new MaterialDetailResponseDTO();

    String fsImageName = null;
    Optional<Material> materialDb = materialRepository.findByMaterialNumber(dto.getMaterial());
    if (materialDb.isPresent()) {
      fsImageName = materialDb.get().getFsImageName();
    }

    ResponseEntity<MaterialDetail> result = restTemplate.exchange(FINAL_URL_MATERIAL_DETAIL, HttpMethod.GET, new HttpEntity<>(getHeaders()), MaterialDetail.class);
    if (result.getStatusCodeValue() == 200) {
      if (Objects.requireNonNull(result.getBody()).getData().getResults().size() == 1) {
        MaterialDetail.Data.Entry entry = result.getBody().getData().getResults().get(0);
        log.info("Material Detail Entry Data: {}", entry.toString());
        materialDetailResponseDTO.setMaterial(entry.getMaterial());
        materialDetailResponseDTO.setMaterialName(entry.getMaterialName());
        materialDetailResponseDTO.setImageUrl(materialImageManagement.getMaterialImgUrl(entry.getMaterial()));
        materialDetailResponseDTO.setQuantity(entry.getQuantity());
        materialDetailResponseDTO.setUnitOfMeasure(entry.getUnitofMeasure());
        materialDetailResponseDTO.setCurrency(entry.getCurrency());
        materialDetailResponseDTO.setNetPrice(entry.getNetPrice());
        materialDetailResponseDTO.setNetValue(entry.getNetValue());
        materialDetailResponseDTO.setStockQuantity(entry.getStockQty());
        materialDetailResponseDTO.setWeightUnit(entry.getWeightUnit());
        materialDetailResponseDTO.setWeight(entry.getWeight());
        materialDetailResponseDTO.setMessage(entry.getMessage());
        materialDetailResponseDTO.setMinimumOrderQuantity(entry.getMinimumOrderQty());
        materialDetailResponseDTO.setTaxAmount(entry.getTaxAmount());
        materialDetailResponseDTO.setTaxPercent(entry.getTaxPercent().replaceAll("\\s", ""));
        materialDetailResponseDTO.setProductStatus(entry.getProductStatus());
      }
    }
    return Try.success(materialDetailResponseDTO)
            .orElse(() -> Try.failure(new Exception("Failure when retrieve detail material")));
  }


  @Override
  public List<MaterialRelatedResponseDTO> getRelatedMaterial(RelatedMaterialRequestDTO dto)
          throws Exception {

    Authentication authentication
            = SecurityContextHolder.getContext().getAuthentication();

    UserDetails userDetails
            = (UserDetails) authentication.getPrincipal();

    log.info(">>> Username: {}", userDetails.getUsername());
    log.info(">>> User has authorities: {} ", userDetails.getAuthorities());

    var user
            = userRepository.findByUsername(userDetails.getUsername());

    if (!user.isDefined()) {
      throw new Exception("Not found user with username = " + userDetails.getUsername());
    }

    String customer;

    if (user.get().getUserType().equals(UserType.EXTERNAL_USER)) {
      customer = user.get().getSapCustomerId();
    } else {
      if (dto.getSap_customer_id() == null || dto.getSap_customer_id().equals("")) {
        throw new Exception("" +
                "You're sale person -> need provide the customer for creating SO on behave"
        );
      }

      List<User> userCustomers = userRepository.findAllBySapCustomerId(dto.getSap_customer_id());
      if (userCustomers.isEmpty()) {
        log.info("Not found any user customer match with sap customer id = {}"
                , dto.getSap_customer_id());
        return Collections.emptyList();
      }

      customer = dto.getSap_customer_id();
    }

    var urlMaterialRelated = URL_MATERIAL_RELATED +
            "Customer eq " + "'" + customer + "'" +
            " and Material eq " + "'" + dto.getMaterial() + "'" +
            " and UnitofMeasure eq " + "'" + dto.getUnitOfMeasure() + "'" +
            " and Quantity eq " + "'" + dto.getQuantity() + "'";

    log.info("Final URL = {}", urlMaterialRelated);


    ResponseEntity<MaterialDetail> result = restTemplate.exchange(urlMaterialRelated,
            HttpMethod.GET,
            new HttpEntity<>(getHeaders()),
            MaterialDetail.class
    );

    if (result.getStatusCodeValue() == 200) {
      if (!Objects.requireNonNull(result.getBody()).getData().getResults().isEmpty()) {

        return result.getBody().getData().getResults().stream().map(
                entry -> MaterialRelatedResponseDTO.builder()
                        .material(entry.getMaterial())
                        .materialName(entry.getMaterialName())
                        .imageUrl(materialImageManagement.getMaterialImgUrl(entry.getMaterial()))
                        .quantity(entry.getQuantity())
                        .unitOfMeasure(entry.getUnitofMeasure())
                        .currency(entry.getCurrency())
                        .netPrice(entry.getNetPrice())
                        .netValue(entry.getNetValue())
                        .stockQuantity(entry.getStockQty())
                        .weightUnit(entry.getWeightUnit())
                        .weight(entry.getWeight())
                        .message(entry.getMessage())
                        .minimumOrderQuantity(entry.getMinimumOrderQty())
                        .taxAmount(entry.getTaxAmount())
                        .taxPercent(entry.getTaxPercent().replaceAll("\\s", ""))
                        .productStatus(entry.getProductStatus())
                        .baseUnit(entry.getBaseUnit())
                        .salesDoctype(entry.getSalesDoctype())
                        .division(entry.getDivision())
                        .distributionChannel(entry.getDistributionChannel())
                        .salesOrganization(entry.getSalesOrganization())
                        .plant(entry.getPlant())
                        .relationType(entry.getRelationType())
                        .build()).collect(Collectors.toList());
      }
    }
    return Collections.emptyList();
  }


  @Override
  public List<ObjectCodeMaterialResponseDTO> objectCodeMaterial(ObjectCodeMaterialRequestDTO dto) throws Exception {

    Authentication authentication
            = SecurityContextHolder.getContext().getAuthentication();

    UserDetails userDetails
            = (UserDetails) authentication.getPrincipal();

    log.info(">>> Username: {}", userDetails.getUsername());
    log.info(">>> User has authorities: {} ", userDetails.getAuthorities());

    var user
            = userRepository.findByUsername(userDetails.getUsername());

    if (!user.isDefined()) {
      throw new Exception("Not found user with username = " + userDetails.getUsername());
    }

    String customer;

    if (user.get().getUserType().equals(UserType.EXTERNAL_USER)) {
      customer = user.get().getSapCustomerId();
    } else {
      if (dto.getSap_customer_id() == null || dto.getSap_customer_id().equals("")) {
        throw new Exception("" +
                "You're sale person -> need provide the customer for creating SO on behave"
        );
      }

      List<User> userCustomers = userRepository.findAllBySapCustomerId(dto.getSap_customer_id());
      if (userCustomers.isEmpty()) {
        log.info("Not found any user customer match with sap customer id = {}"
                , dto.getSap_customer_id());
        return Collections.emptyList();
      }
    }

    var urlMaterialObjectCode = URL_MATERIAL_OBJECTCODE +
            "ObjectCode eq " + "'" + dto.getObjectCode() + "'";

    log.info("Final URL = {}", urlMaterialObjectCode);


    ResponseEntity<MaterialObjectType> result = restTemplate.exchange(urlMaterialObjectCode,
            HttpMethod.GET,
            new HttpEntity<>(getHeaders()),
            MaterialObjectType.class
    );

    if (result.getStatusCodeValue() == 200) {
      if (!Objects.requireNonNull(result.getBody()).getData().getResults().isEmpty()) {

        return result.getBody().getData().getResults().stream().map(
                        entry -> ObjectCodeMaterialResponseDTO.builder()
                                .id(entry.getId())
                                .objectCode(entry.getObjectCode())
                                .description(entry.getDescription())
                                .language(entry.getLanguage())
                                .build())
                .collect(Collectors.toList());
      }
    }
    return Collections.emptyList();
  }

  // ------------------------------------------------ //
  private static HttpHeaders getHeaders() {
    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth("ALPPORTAL", "AIS$202408VN");
    headers.add("Content-Type", "application/json");
    return headers;
  }
}