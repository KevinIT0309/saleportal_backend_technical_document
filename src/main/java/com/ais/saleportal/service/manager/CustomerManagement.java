package com.ais.saleportal.service.manager;

import com.ais.saleportal.dto.response.CustomerDashboardResponseDTO;
import io.vavr.control.Try;

public interface CustomerManagement {

    Try<CustomerDashboardResponseDTO> customer_dashboard(String sap_api_url, String sap_customer_id);
    
}
