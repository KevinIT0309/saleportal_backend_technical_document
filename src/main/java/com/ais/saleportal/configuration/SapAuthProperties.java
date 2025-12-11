package com.ais.saleportal.configuration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpHeaders;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ConfigurationProperties(prefix = "sap.auth")
public class SapAuthProperties {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private String username;
    private String password;

    @Value("${sap.url1}")
    private String SAP_URL_1;

    public final static String URL_SAP_SO = "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json";

    public HttpHeaders getHeaders(){
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        headers.add("Content-Type", "application/json");
        return headers;
    }

    public HttpHeaders getHeadersFetch(Boolean fetch_CSRF_token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        headers.add("Content-Type", "application/json");
        if (fetch_CSRF_token) {
            headers.add("X-CSRF-Token", "Fetch");
        }
        return headers;
    }

    public HttpHeaders getHeadersFetchSaleOrder(Boolean fetch_CSRF_token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        headers.add("Content-Type", "application/json");
        if (fetch_CSRF_token) {
            headers.add("X-CSRF-Token", "Fetch");
        }
        return headers;
    }

    public HttpHeaders getHeadersCreateSaleOrder(String X_CSRF_Token, String cookie) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(username, password);
        headers.add("Cookie", cookie);
        headers.add("Accept", "application/json");
        headers.add("X-CSRF-Token", X_CSRF_Token);
        headers.add("Content-Type", "application/json");
        return headers;
    }
}
