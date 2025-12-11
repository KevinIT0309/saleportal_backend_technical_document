package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.dto.response.CustomerDashboardResponseDTO;
import com.ais.saleportal.service.endservice.CustomerService;
import com.ais.saleportal.service.manager.CustomerManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerManagement customerManagement;

    @Override
    public Try<CustomerDashboardResponseDTO> customer_dashboard(String sap_api_url, String sap_customer_id) {
        return customerManagement.customer_dashboard(sap_api_url, sap_customer_id);
    }

}
