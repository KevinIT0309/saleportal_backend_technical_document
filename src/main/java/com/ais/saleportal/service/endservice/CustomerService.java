package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.response.CustomerDashboardResponseDTO;
import io.vavr.control.Try;

public interface CustomerService {

    Try<CustomerDashboardResponseDTO> customer_dashboard(String sap_api_url, String sap_customer_id);

}
