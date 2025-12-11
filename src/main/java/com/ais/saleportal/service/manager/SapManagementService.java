package com.ais.saleportal.service.manager;

import com.ais.saleportal.configuration.SapAuthProperties;
import com.ais.saleportal.service.sapdto.Empty;
import io.vavr.control.Try;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@Slf4j
public class SapManagementService {

    @Value("${sap.url}")
    private String SAP_URL;

    private final RestTemplate restTemplate;
    private final SapAuthProperties sapAuthProperties;

    public SapManagementService(RestTemplate restTemplate, SapAuthProperties sapAuthProperties){
        this.restTemplate = restTemplate;
        this.sapAuthProperties = sapAuthProperties;
        log.info(":: Initial bean <SapManagementService> completed");
    }

    public Try<Object> sapApiGet(String sap_api_url) {

        String FINAL_URL = SAP_URL + sap_api_url;
        log.info("Final URL: {}", FINAL_URL);
        ResponseEntity<Map> response = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(sapAuthProperties.getHeaders()), Map.class);
        Object sapData = response.getBody();
        return Try.success(sapData);

    }

    public Try<Object> sapApiPost(String sap_api_url, Object requestBody) {

        String FINAL_URL = SAP_URL + sap_api_url;
        log.info("FINAL URL: {}", FINAL_URL);

        String csrf_token = "";
        StringBuffer cookie = new StringBuffer();
        String URL_RETRIEVE_CSRF_TOKEN = sapAuthProperties.getSAP_URL_1() + SapAuthProperties.URL_SAP_SO;
        log.info("URL_RETRIEVE_CSRF_TOKEN: {}", URL_RETRIEVE_CSRF_TOKEN);
        ResponseEntity<Empty> result_ = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET
                , new HttpEntity<>(sapAuthProperties.getHeadersFetch(true)), Empty.class);

        if (result_.getStatusCodeValue() == 200) {
            csrf_token = result_.getHeaders().getFirst("x-csrf-token");
            java.util.List<String> list = result_.getHeaders().get("set-cookie");
            for (String x : list) {
                cookie.append(x).append(";");
            }
            log.info("=====> CSRF token value = {} and cookie = {}", csrf_token, cookie);
        }

        HttpHeaders headers = sapAuthProperties.getHeadersCreateSaleOrder(csrf_token, cookie.toString());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Object> response = restTemplate.exchange(
                    FINAL_URL,
                    HttpMethod.POST,
                    requestEntity,
                    Object.class
            );
            return Try.success(response.getBody());
        } catch (Exception e) {
            log.error("Error during POST request to SAP API", e);
            return Try.failure(e);
        }

    }

}
