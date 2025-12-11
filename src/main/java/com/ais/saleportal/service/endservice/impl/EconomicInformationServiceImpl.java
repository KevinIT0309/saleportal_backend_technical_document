package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.dto.request.EconomicRequestDTO;
import com.ais.saleportal.dto.response.EconomicInformationResponseDTO;
import com.ais.saleportal.service.endservice.EconomicInformationService;
import com.ais.saleportal.service.manager.EconomicInformationManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EconomicInformationServiceImpl implements EconomicInformationService {

    @Autowired
    private EconomicInformationManagement economicInformationManagement;

    @Override
    public Try<Object> retrieveCreditLimit(String sap_api_url) {
        return economicInformationManagement.retrieveCreditLimit(sap_api_url);
    }

    @Override
    public Try<Object> retrieveDebtRatio(String sap_api_url) {
        return economicInformationManagement.retrieveDebtRatio(sap_api_url);
    }

}
