package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.SurveyTransferDataDTO;
import com.ais.saleportal.dto.response.SurveyResponseDTO;
import io.vavr.control.Try;

import java.util.List;

public interface SurveyService {

    List<SurveyResponseDTO> list();

    Try<SurveyResponseDTO> searchOne(String ma_dai_ly);

    Try<SurveyTransferDataDTO> create_update_delete(SurveyTransferDataDTO dto);

}
