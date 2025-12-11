package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.configuration.SapAuthProperties;
import com.ais.saleportal.dto.request.EconomicRequestDTO;
import com.ais.saleportal.dto.response.EconomicInformationResponseDTO;
import com.ais.saleportal.service.manager.EconomicInformationManagement;
import com.ais.saleportal.service.sapdto.CustomerCreditLimit;
import com.ais.saleportal.service.sapdto.CustomerDebtRatio;
import com.ais.saleportal.util.SapDataExtractor;
import io.vavr.control.Try;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class EconomicInformationManagementImpl implements EconomicInformationManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final String SAP_ROOT_URL;

    private final RestTemplate restTemplate;
    private final SapAuthProperties authProperties;

    public EconomicInformationManagementImpl(
            @Value("${sap.url}") String sapUrl,
            RestTemplate restTemplate,
            SapAuthProperties authProperties) {

        this.restTemplate = restTemplate;
        this.authProperties = authProperties;

//        this.URL_CUSTOMER_CREDIT_LIMIT = sapUrl + "sap/opu/odata/sap/ZREAD_CREDIT_LIMIT_SRV/CreditLimitItemSet?$format=json&$filter=Partner eq ";
//        this.URL_CUSTOMER_DEBT_RATIO = sapUrl + "sap/opu/odata/sap/ZREAD_CREDIT_LIMIT_SRV/OpenItemBalanceSet?$format=json&$filter=Partner eq ";
        this.SAP_ROOT_URL = sapUrl;
        logger.info(":: Initial bean <EconomicInformationManagement> completed");
    }


//    @Override
//    public Try<Map<String, Object>> retrieveEconomicInformation(EconomicRequestDTO dto) {
//
//        String FINAL_URL_CUSTOMER_CREDIT_LIMIT = URL_CUSTOMER_CREDIT_LIMIT + "'" + dto.getSap_customer_id() + "' and CreditSgmnt eq " + "'" + dto.getCredit_segment() + "'";
//        String FINAL_URL_CUSTOMER_DEBT_RATIO = URL_CUSTOMER_DEBT_RATIO + "'" + dto.getSap_customer_id() + "' and CreditSgmnt eq " + "'" + dto.getCredit_segment() + "'";
//
//        logger.info("FINAL_URL_CUSTOMER_CREDIT_LIMIT: {}", FINAL_URL_CUSTOMER_CREDIT_LIMIT);
//        logger.info("FINAL_URL_CUSTOMER_DEBT_RATIO: {}", FINAL_URL_CUSTOMER_DEBT_RATIO);
//
//        // Step 1: Retrieve result from APIs
//        ResponseEntity<Map> response_creditLimit = restTemplate.exchange(FINAL_URL_CUSTOMER_CREDIT_LIMIT, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
//        ResponseEntity<Map> response_debtRatio = restTemplate.exchange(FINAL_URL_CUSTOMER_DEBT_RATIO, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
//
//        Optional<Map<String, Object>> creditLimitData = SapDataExtractor.extractSapEntry(response_creditLimit);
//        Optional<Map<String, Object>> debtRatioData = SapDataExtractor.extractSapEntry(response_debtRatio);
//
//        // Step 2: Combine data
//        Map<String, Object> combinedResult = new HashMap<>();
//
//        creditLimitData.ifPresent(data -> {
//            combinedResult.put("customerCreditLimit", data);
//        });
//        debtRatioData.ifPresent(data -> {
//            combinedResult.put("customerDebtRatio", data);
//        });
//
//        logger.info(":: Final economic data: {}", combinedResult.toString());
//        // Step 3: Return the result
//        return Try.success(combinedResult);
//    }

    @Override
    public Try<Object> retrieveCreditLimit(String sap_api_url) {

        // sap_api_url: ZREAD_CREDIT_LIMIT_SRV/CreditLimitItemSet?$format=json&$filter=Partner eq ";
        String FINAL_URL = SAP_ROOT_URL + sap_api_url;
        logger.info("Final URL: {}", FINAL_URL);

        ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
        Object sapData = response.getBody();
        return Try.success(sapData);

    }

    @Override
    public Try<Object> retrieveDebtRatio(String sap_api_url) {

        // sap_api_url: ZREAD_CREDIT_LIMIT_SRV/OpenItemBalanceSet?$format=json&$filter=Partner eq "
        String FINAL_URL = SAP_ROOT_URL + sap_api_url;
        logger.info("Final URL: {}", FINAL_URL);

        ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(authProperties.getHeaders()), Map.class);
        Object sapData = response.getBody();
        return Try.success(sapData);
    }
}
