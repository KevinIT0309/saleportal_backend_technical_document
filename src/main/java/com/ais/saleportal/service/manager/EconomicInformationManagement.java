package com.ais.saleportal.service.manager;

import com.ais.saleportal.dto.request.EconomicRequestDTO;
import com.ais.saleportal.dto.response.EconomicInformationResponseDTO;
import io.vavr.control.Try;

import java.util.Map;

public interface EconomicInformationManagement {

    Try<Object> retrieveCreditLimit(String sap_api_url);

    Try<Object> retrieveDebtRatio(String sap_api_url);

}
