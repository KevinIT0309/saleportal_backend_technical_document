package com.ais.saleportal.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SurveyTransferDataDTO {

    @JsonProperty("MA_DAI_LY")
    private String MA_DAI_LY;

    @JsonProperty("TEN_DL_CAP2")
    private String TEN_DL_CAP2;

    @JsonProperty("TAN_SUAT")
    private String TAN_SUAT;

    @JsonProperty("NGAY_KHAO_SAT")
    private String NGAY_KHAO_SAT;

    @JsonProperty("NGUOI_LIEN_HE")
    private String NGUOI_LIEN_HE;

    @JsonProperty("SDT")
    private String SDT;

    @JsonProperty("DIA_CHI_CUA_HANG")
    private String DIA_CHI_CUA_HANG;

    @JsonProperty("KINH_DOANH_ALP")
    private String KINH_DOANH_ALP;

    @JsonProperty("NHAP_HANG_NPP")
    private String NHAP_HANG_NPP;

    @JsonProperty("TONG_SAN_LUONG_THANG")
    private String TONG_SAN_LUONG_THANG;

    @JsonProperty("HANG_ALP_TI_LE")
    private String HANG_ALP_TI_LE;

    @JsonProperty("MAU_SAC_TI_LE")
    private String MAU_SAC_TI_LE;

    @JsonProperty("SAN_PHAM_CHU_LUC")
    private String SAN_PHAM_CHU_LUC;

    @JsonProperty("NHAN_XINGFA_KD")
    private String NHAN_XINGFA_KD;

    @JsonProperty("NHAN_THONG_DUNG_KD")
    private String NHAN_THONG_DUNG_KD;

    @JsonProperty("TONG_DT_THANG")
    private String TONG_DT_THANG;

    @JsonProperty("UOC_TON_KHO")
    private Integer UOC_TON_KHO;

    @JsonProperty("TAN_SUAT_DAT")
    private String TAN_SUAT_DAT;

    @JsonProperty("DON_HANG_TOI_THIEU")
    private String DON_HANG_TOI_THIEU;

    @JsonProperty("TI_LE_ZINGFA_THONG_DUNG")
    private String TI_LE_ZINGFA_THONG_DUNG;

    @JsonProperty("SO_NAM_HD")
    private Integer SO_NAM_HD;

    @JsonProperty("HE_THONG_CH")
    private Integer HE_THONG_CH;

    @JsonProperty("SL_NHAN_VIEN")
    private Integer SL_NHAN_VIEN;

    @JsonProperty("HINH_ANH_1")
    private String HINH_ANH_1;

    @JsonProperty("HINH_ANH_2")
    private String HINH_ANH_2;

    @JsonProperty("HINH_ANH_3")
    private String HINH_ANH_3;

    @JsonProperty("HINH_ANH_4")
    private String HINH_ANH_4;

    @JsonProperty("HINH_ANH_5")
    private String HINH_ANH_5;

    @JsonProperty("TOA_DO_X")
    private String TOA_DO_X;

    @JsonProperty("TOA_DO_Y")
    private String TOA_DO_Y;

    @JsonProperty("MODE")
    private String MODE;

    @JsonProperty("MESSAGE_TYPE")
    private String MESSAGE_TYPE;

    @JsonProperty("MESSAGE_CONTENT")
    private String MESSAGE_CONTENT;
}
