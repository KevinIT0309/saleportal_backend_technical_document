package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.dto.request.SurveyTransferDataDTO;
import com.ais.saleportal.dto.response.SurveyResponseDTO;
import com.ais.saleportal.service.endservice.SurveyService;
import com.ais.saleportal.service.manager.SurveyManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SurveyServiceImpl implements SurveyService {

    @Autowired
    private SurveyManagement surveyManagement;

    @Override
    public List<SurveyResponseDTO> list() {
        return surveyManagement.list();
    }

    @Override
    public Try<SurveyResponseDTO> searchOne(String ma_dai_ly) {
        return surveyManagement.searchOne(ma_dai_ly);
    }

    @Override
    public Try<SurveyTransferDataDTO> create_update_delete(SurveyTransferDataDTO dto) {
        return surveyManagement.create_update_delete(dto);
    }

}
