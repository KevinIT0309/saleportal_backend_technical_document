package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.enumeration.UserType;
import com.ais.saleportal.dto.request.SurveyTransferDataDTO;
import com.ais.saleportal.dto.response.SaleOrderCreateResponseDTO;
import com.ais.saleportal.dto.response.SurveyResponseDTO;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.SurveyManagement;
import com.ais.saleportal.service.sapdto.Empty;
import com.ais.saleportal.service.sapdto.Survey;
import io.vavr.control.Try;
import lombok.val;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class SurveyManagementImpl implements SurveyManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final String sapUrl;
    private final RestTemplate restTemplate;
    private final UserRepository userRepository;
    private final String URL_SAP_SURVEY;
    private final String URL_SAP_SURVEY_DETAIL;
    private final String URL_SAP_SURVEY_CRUD;

    public SurveyManagementImpl(
        @Value("${sap.url}") String sapUrl,
        RestTemplate restTemplate,
        UserRepository userRepository) {

        this.sapUrl = sapUrl;
        this.restTemplate = restTemplate;
        this.userRepository = userRepository;
        this.URL_SAP_SURVEY = sapUrl + "sap/opu/odata/SAP/ZAIS_ODATA_DAI_LY_SRV/DataSet?$format=json";
        this.URL_SAP_SURVEY_DETAIL = sapUrl + "sap/opu/odata/SAP/ZAIS_ODATA_DAI_LY_SRV/DataSet";
        this.URL_SAP_SURVEY_CRUD = sapUrl + "sap/opu/odata/SAP/ZAIS_ODATA_DAI_LY_SRV/DataSet";
    }

    @Override
    public List<SurveyResponseDTO> list() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        val current_user = userRepository.findByUsername(userDetails.getUsername());
        if (!current_user.isDefined()) {
            return null;
        }

        if (current_user.get().getUserType().equals(UserType.INTERNAL_USER)){
            List<SurveyResponseDTO> surveys = new ArrayList<>();
            String FINAL_URL = URL_SAP_SURVEY;

            ResponseEntity<Survey> result = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(getHeaders(false)), Survey.class);
            logger.info(">> Status code = {}", result.getStatusCodeValue());
            if (result.getStatusCodeValue() == 200) {
                logger.info("Size of result: {}", result.getBody().getData().getResults().size());
                for (Survey.Data.Entry entry : result.getBody().getData().getResults()) {
                    surveys.add(
                            new SurveyResponseDTO(
                                    entry.getMA_DAI_LY(),
                                    entry.getTEN_DL_CAP2(),
                                    entry.getTAN_SUAT(),
                                    entry.getNGAY_KHAO_SAT(),
                                    entry.getNGUOI_LIEN_HE(),
                                    entry.getSDT(),
                                    entry.getDIA_CHI_CUA_HANG(),
                                    entry.getKINH_DOANH_ALP(),
                                    entry.getNHAP_HANG_NPP(),
                                    entry.getTONG_SAN_LUONG_THANG(),
                                    entry.getHANG_ALP_TI_LE(),
                                    entry.getMAU_SAC_TI_LE(),
                                    entry.getSAN_PHAM_CHU_LUC(),
                                    entry.getNHAN_XINGFA_KD(),
                                    entry.getNHAN_THONG_DUNG_KD(),
                                    entry.getTONG_DT_THANG(),
                                    entry.getUOC_TON_KHO(),
                                    entry.getTAN_SUAT_DAT(),
                                    entry.getDON_HANG_TOI_THIEU(),
                                    entry.getTI_LE_ZINGFA_THONG_DUNG(),
                                    entry.getSO_NAM_HD(),
                                    entry.getHE_THONG_CH(),
                                    entry.getSL_NHAN_VIEN(),
                                    entry.getHINH_ANH_1(),
                                    entry.getHINH_ANH_2(),
                                    entry.getHINH_ANH_3(),
                                    entry.getHINH_ANH_4(),
                                    entry.getHINH_ANH_5(),
                                    entry.getTOA_DO_X(),
                                    entry.getTOA_DO_Y(),
                                    entry.getMODE(),
                                    entry.getMESSAGE_TYPE(),
                                    entry.getMESSAGE_CONTENT()
                            )
                    );
                }
            }
            return surveys;
        }

        return null;

    }




    @Override
    public Try<SurveyResponseDTO> searchOne(String ma_dai_ly) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        val current_user = userRepository.findByUsername(userDetails.getUsername());

        if (!current_user.isDefined()) {
            logger.info("Not Found user with username = {}", userDetails.getUsername());
            return null;// Not found user with username
        }

        SurveyResponseDTO surveyResponseDTO = new SurveyResponseDTO();

        if (current_user.get().getUserType().equals(UserType.INTERNAL_USER)){
            String FINAL_URL = URL_SAP_SURVEY_DETAIL + "?$filter=MA_DAI_LY eq'" + ma_dai_ly + "'&$format=json";
            logger.info("Final URL: {}", FINAL_URL);

            ResponseEntity<Survey> result = restTemplate.exchange(FINAL_URL, HttpMethod.GET, new HttpEntity<>(getHeaders(false)), Survey.class);
            logger.info(">> Status code = {}", result.getStatusCodeValue());

            if (result.getStatusCodeValue() == 200) {

                if (result.getBody().getData().getResults().size() > 0){
                    Survey.Data.Entry entry = result.getBody().getData().getResults().get(0);
                    logger.info("Data entry: {}", entry.toString());

                    surveyResponseDTO.setMA_DAI_LY(entry.getMA_DAI_LY());
                    surveyResponseDTO.setTEN_DL_CAP2(entry.getTEN_DL_CAP2());
                    surveyResponseDTO.setTAN_SUAT(entry.getTAN_SUAT());
                    surveyResponseDTO.setNGAY_KHAO_SAT(entry.getNGAY_KHAO_SAT());
                    surveyResponseDTO.setNGUOI_LIEN_HE(entry.getNGUOI_LIEN_HE());
                    surveyResponseDTO.setSDT(entry.getSDT());
                    surveyResponseDTO.setDIA_CHI_CUA_HANG(entry.getDIA_CHI_CUA_HANG());
                    surveyResponseDTO.setKINH_DOANH_ALP(entry.getKINH_DOANH_ALP());
                    surveyResponseDTO.setNHAP_HANG_NPP(entry.getNHAP_HANG_NPP());
                    surveyResponseDTO.setTONG_SAN_LUONG_THANG(entry.getTONG_SAN_LUONG_THANG());
                    surveyResponseDTO.setHANG_ALP_TI_LE(entry.getHANG_ALP_TI_LE());
                    surveyResponseDTO.setMAU_SAC_TI_LE(entry.getMAU_SAC_TI_LE());
                    surveyResponseDTO.setSAN_PHAM_CHU_LUC(entry.getSAN_PHAM_CHU_LUC());
                    surveyResponseDTO.setNHAN_XINGFA_KD(entry.getNHAN_XINGFA_KD());
                    surveyResponseDTO.setNHAN_THONG_DUNG_KD(entry.getNHAN_THONG_DUNG_KD());
                    surveyResponseDTO.setTONG_DT_THANG(entry.getTONG_DT_THANG());
                    surveyResponseDTO.setUOC_TON_KHO(entry.getUOC_TON_KHO());
                    surveyResponseDTO.setTAN_SUAT_DAT(entry.getTAN_SUAT_DAT());
                    surveyResponseDTO.setDON_HANG_TOI_THIEU(entry.getDON_HANG_TOI_THIEU());
                    surveyResponseDTO.setTI_LE_ZINGFA_THONG_DUNG(entry.getTI_LE_ZINGFA_THONG_DUNG());
                    surveyResponseDTO.setSO_NAM_HD(entry.getSO_NAM_HD());
                    surveyResponseDTO.setHE_THONG_CH(entry.getHE_THONG_CH());
                    surveyResponseDTO.setSL_NHAN_VIEN(entry.getSL_NHAN_VIEN());
                    surveyResponseDTO.setHINH_ANH_1(entry.getHINH_ANH_1());
                    surveyResponseDTO.setHINH_ANH_2(entry.getHINH_ANH_2());
                    surveyResponseDTO.setHINH_ANH_3(entry.getHINH_ANH_3());
                    surveyResponseDTO.setHINH_ANH_4(entry.getHINH_ANH_4());
                    surveyResponseDTO.setHINH_ANH_5(entry.getHINH_ANH_5());
                    surveyResponseDTO.setTOA_DO_X(entry.getTOA_DO_X());
                    surveyResponseDTO.setTOA_DO_Y(entry.getTOA_DO_Y());
                    surveyResponseDTO.setMODE(entry.getMODE());
                    surveyResponseDTO.setMESSAGE_TYPE(entry.getMESSAGE_TYPE());
                    surveyResponseDTO.setMESSAGE_CONTENT(entry.getMESSAGE_CONTENT());
                } else {
                    return Try.failure(new Exception("Not found survey with id = " + ma_dai_ly));
                }

            } else {
                return Try.failure(new Exception("Not found survey with id = " + ma_dai_ly));
            }
        }
        return Try.success(surveyResponseDTO)
            .orElse(() -> Try.failure(new Exception("Failure when retrieve survey detail")));
    }


    @Override
    public Try<SurveyTransferDataDTO> create_update_delete(SurveyTransferDataDTO dto) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        val current_user = userRepository.findByUsername(userDetails.getUsername());

        if (!current_user.isDefined()) {
            logger.info("Not Found user with username = {}", userDetails.getUsername());
            return null;// Not found user with username
        }

        if (current_user.get().getUserType().equals(UserType.INTERNAL_USER)){

            // Step 1: Get CSRF TOKEN
            String csrf_token = "";
            StringBuffer cookie = new StringBuffer("");
            String URL_RETRIEVE_CSRF_TOKEN = sapUrl + "sap/opu/odata/SAP/ZALP_SALES_ORDER_SRV/SOHeader?$format=json";

            logger.info("Final URL: {}", URL_RETRIEVE_CSRF_TOKEN);

            ResponseEntity<Empty> result = restTemplate.exchange(URL_RETRIEVE_CSRF_TOKEN, HttpMethod.GET, new HttpEntity<>(getHeaders(true)), Empty.class);
            if (result.getStatusCodeValue() == 200) {
                csrf_token = result.getHeaders().getFirst("x-csrf-token");
                List<String> list = result.getHeaders().get("set-cookie");
                for (String x : list) {
                    cookie.append(x).append(";");
                }
                logger.info("=====> CSRF token value = {F} and cookie = {}", csrf_token, cookie);
            }

            logger.info("URL CUD SURVEY = {}", URL_SAP_SURVEY_CRUD);
            logger.info("REQUEST BODY = {}", dto.toString());

            ResponseEntity<String> response_cud_survey = restTemplate.exchange(URL_SAP_SURVEY_CRUD, HttpMethod.POST, new HttpEntity<>(dto, getHeadersForCrudSurvey(csrf_token, cookie.toString())), String.class);
            logger.info(">> Status code = {}", response_cud_survey.getStatusCodeValue());

            if (response_cud_survey.getStatusCodeValue() == 201) {
                return Try.success(dto);
            }
            else {
                return Try.failure(new Exception("Failure CUD survey"));
            }
        }

        return Try.failure(new Exception("Failure CUD survey"));
    }




    // TODO: Support get header
    private static HttpHeaders getHeaders(Boolean fetch_CSRF_token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("ALPPORTAL", "AIS$202408VN");
        headers.add("Content-Type", "application/json");
        if (fetch_CSRF_token) {
            headers.add("X-CSRF-Token", "Fetch");
        }
        return headers;
    }


    // TODO: Support get header
    private HttpHeaders getHeadersForCrudSurvey(String X_CSRF_Token, String cookie) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("ALPPORTAL", "AIS$202408VN");
        headers.add("Content-Type", "application/json");
        headers.add("X-CSRF-Token", X_CSRF_Token);
        headers.add("Cookie", cookie);
        headers.add("Accept", "application/json");

        logger.info("Header info : {}", headers.toString());
        return headers;
    }



}
