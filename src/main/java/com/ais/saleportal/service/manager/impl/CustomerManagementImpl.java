package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.configuration.SapAuthProperties;
import com.ais.saleportal.domain.Role;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.RoleName;
import com.ais.saleportal.dto.response.AuthResponseDTO;
import com.ais.saleportal.dto.response.CustomerDashboardResponseDTO;
import com.ais.saleportal.repository.ContactPersonCustomerAssignmentRepository;
import com.ais.saleportal.repository.SaleCustomerAssignmentRepository;
import com.ais.saleportal.repository.SapCustomerRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.CustomerManagement;
import com.ais.saleportal.service.manager.mapper.CentralMapper;
import com.ais.saleportal.service.sapdto.CustomerDashboard;
import com.ais.saleportal.service.sapdto.MonthDetail;
import com.ais.saleportal.service.sapdto.QuarterDetail;
import com.ais.saleportal.service.sapdto.YearDetail;
import com.ais.saleportal.util.SapDataExtractor;
import io.vavr.control.Try;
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

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomerManagementImpl implements CustomerManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final String SAP_ROOT_URL;

    private final RestTemplate restTemplate;
    private final SapAuthProperties authProperties;
    private final SapCustomerRepository sapCustomerRepository;
    private final UserRepository userRepository;
    private final SaleCustomerAssignmentRepository saleCustomerAssignmentRepository;
    private final ContactPersonCustomerAssignmentRepository contactPersonCustomerAssignmentRepository;

//    private final CentralMapper centralMapper;

    public CustomerManagementImpl(@Value("${sap.url}") String sapUrl,
                                  RestTemplate restTemplate,
                                  SapAuthProperties authProperties,
                                  SapCustomerRepository sapCustomerRepository,
                                  UserRepository userRepository,
                                  SaleCustomerAssignmentRepository saleCustomerAssignmentRepository,
                                  ContactPersonCustomerAssignmentRepository contactPersonCustomerAssignmentRepository
//                                  CentralMapper centralMapper
    ) {
        this.restTemplate = restTemplate;
        this.authProperties = authProperties;
        this.sapCustomerRepository = sapCustomerRepository;
        this.userRepository = userRepository;
        this.saleCustomerAssignmentRepository = saleCustomerAssignmentRepository;
        this.contactPersonCustomerAssignmentRepository = contactPersonCustomerAssignmentRepository;
//        this.centralMapper = centralMapper;

        this.SAP_ROOT_URL = sapUrl;
        logger.info(":: Initial bean <CustomerManagement> completed");
    }


    @Override
    public Try<CustomerDashboardResponseDTO> customer_dashboard(String sap_api_url, String sap_customer_id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        if (sap_customer_id == null || sap_customer_id.equals("")){
            return Try.failure(new Exception("Cần cung cấp mã Sap Customer ID"));
        }
        // TODO: Pre-check user existing in system
        val sap_customer = sapCustomerRepository.findByCustomer(sap_customer_id);
        if (sap_customer.isEmpty()){
            return Try.failure(new Exception("Not found Sap Customer with sap_customer_id = " + sap_customer_id));
        }

        val customer = userRepository.findBySapCustomerIdAndRolesRoleName(sap_customer_id, RoleName.ROLE_CUSTOMER);
        if (customer.isEmpty()){
            return Try.failure(new Exception("Not found customer user with sap_customer_id = " + sap_customer_id));
        }

        CustomerDashboardResponseDTO customerDashboardResponseDTO = new CustomerDashboardResponseDTO();
        CustomerDashboardResponseDTO.CustomerInfo customerInfo;

        CustomerDashboardResponseDTO.CustomerInfo.SapCustomerInfoEmbedded sapCustomerInfoEmbedded =
            CustomerDashboardResponseDTO.CustomerInfo.SapCustomerInfoEmbedded.builder()
            .Customer(sap_customer.get().getCustomer())
            .Name1(sap_customer.get().getName1())
            .Name2(sap_customer.get().getName2())
            .Street(sap_customer.get().getStreet())
            .HouseNumber(sap_customer.get().getHouseNumber())
            .PostalCode(sap_customer.get().getPostalCode())
            .City(sap_customer.get().getCity())
            .Country(sap_customer.get().getCountry())
            .CountryDesc(sap_customer.get().getCountryDesc())
            .build();

        /** Todo - start: Retrieve list of contact person assigned to this customer **/
        List<CustomerDashboardResponseDTO.CustomerInfo.ContactPerson> contactPersons = new ArrayList<>();
        List<Long> contactPersonIdList;
        contactPersonIdList = contactPersonCustomerAssignmentRepository.findAllBySapCustomerNumber(sap_customer_id)
        .stream().map(x -> Long.valueOf(x.getContactPersonNumber())).collect(Collectors.toList());

        List<User> contactPersonList = userRepository.findByIdIn(contactPersonIdList);
        for (User u : contactPersonList) {
            contactPersons.add(new CustomerDashboardResponseDTO.CustomerInfo.ContactPerson(
                    u.getFirstName(),
                    u.getLastName(),
                    u.getUserStatus(),
                    u.getEmail(),
                    u.getPhone(),
                    u.getAddress(),
                    u.getFsAvatarNameOpt().getOrElse("")
            ));
        }
        /* Todo - end: Retrieve list of contact person assigned to this customer */

        List<CustomerDashboardResponseDTO.CustomerInfo.SalePerson> salePersons = new ArrayList<>();
        List<Long> userIdList;
        userIdList = saleCustomerAssignmentRepository.findAllBySapCustomerNumber(sap_customer_id)
                .stream().map(x -> Long.valueOf(x.getInternalUserNumber())).collect(Collectors.toList());

        logger.info("user id list values = {}", Arrays.toString(userIdList.toArray()));
        logger.info("size of id list value = {}", userIdList.size());
        List<User> userList = userRepository.findByIdIn(userIdList);
        for (User u: userList){
            salePersons.add(new CustomerDashboardResponseDTO.CustomerInfo.SalePerson(
            u.getFirstName(),
            u.getLastName(),
            u.getUserStatus(),
            u.getEmail(),
            u.getPhone(),
            u.getAddress(),
            u.getFsAvatarNameOpt().getOrElse("")
            ));
        }

//        val userDashBo = userList.stream()
//                .filter(x -> x.getPage().toString().equals(Page.DASHBOARD.name())).findFirst();

        Set<Role> roles = customer.get().getRoles();
        Set<String> roleNames = roles.stream().map(e -> e.getRoleName().name()).collect(Collectors.toSet());

        if (roleNames.contains(RoleName.ROLE_CUSTOMER_ORDER.toString())
            ||
            roleNames.contains(RoleName.ROLE_CUSTOMER.toString())){

            customerInfo = CustomerDashboardResponseDTO.CustomerInfo.builder()
                .firstName(sap_customer.get().getName1())
                .lastName(sap_customer.get().getName2())
                .userStatus(null)

                .sapCustomerPhoneNumber(sap_customer.get().getPhoneNumber())
                .sapCustomerTelephoneNumber(sap_customer.get().getTelephoneNumber())
                .sapCustomerEmail(sap_customer.get().getEmail())
                .sapCustomerId(sap_customer.get().getCustomer())

                // section if customer user
                .address(customer.get().getAddress())
                .fsAvatarName(null)
                .sapCustomerInfoEmbedded(sapCustomerInfoEmbedded)
                .salePersons(salePersons)
                .contactPersons(contactPersons)
                .build();
        }

        else {
            customerInfo = CustomerDashboardResponseDTO.CustomerInfo.builder()
                .firstName(sap_customer.get().getName1())
                .lastName(sap_customer.get().getName2())
                .userStatus(null)
                    // section if sale user
                .email(customer.get().getEmail())
                .phone(customer.get().getPhone())

                .sapCustomerId(sap_customer.get().getCustomer())
                .address(customer.get().getAddress())
                .fsAvatarName(null)
                .sapCustomerInfoEmbedded(sapCustomerInfoEmbedded)
                .salePersons(salePersons)
                .contactPersons(contactPersons)
                .build();
        }

        String FINAL_URL = SAP_ROOT_URL + sap_api_url;
        logger.info("Final URL: {}", FINAL_URL);

        ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
        Object sapData = response.getBody();

        customerDashboardResponseDTO.setCustomerInfo(customerInfo);
        customerDashboardResponseDTO.setData(sapData);
        return Try.success(customerDashboardResponseDTO);
    }




}