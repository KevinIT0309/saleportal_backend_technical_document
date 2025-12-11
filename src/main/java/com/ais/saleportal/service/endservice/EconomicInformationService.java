package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.EconomicRequestDTO;
import com.ais.saleportal.dto.response.EconomicInformationResponseDTO;
import io.vavr.control.Try;

import java.util.Map;

public interface EconomicInformationService {

    Try<Object> retrieveCreditLimit(String sap_api_url);

    Try<Object> retrieveDebtRatio(String sap_api_url);

}
