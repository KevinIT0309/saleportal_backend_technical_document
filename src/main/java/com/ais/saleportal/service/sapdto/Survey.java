package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

/**********************
 *  2022 AIS company  *
 **********************/
public class Survey {

    @JsonProperty("d")
    private Survey.Data d;

    public Survey(){}

    public Survey(Survey.Data d){this.d = d;}

    public Survey.Data getData(){
        return this.d;
    }
    public void setData(Survey.Data d){
        this.d = d;
    }

    public static class Data {

        @JsonProperty("results")
        private List<Survey.Data.Entry> results = new ArrayList<>();

        public Data(){
        }
        public Data(List<Survey.Data.Entry> results){
            this.results = results;
        }

        // =-=-=-= Getter =-=-=-= //
        public List<Survey.Data.Entry> getResults(){
            return this.results;
        }
        // =-=-=-= Setter =-=-=-= //
        public void setResult(List<Survey.Data.Entry> results){
            this.results = results;
        }

        public static class Entry {

            @JsonProperty("__metadata")
            private MetaData __metadata;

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


            public Entry() {
            }

            public Entry(MetaData __metadata, String MA_DAI_LY, String TEN_DL_CAP2, String TAN_SUAT, String NGAY_KHAO_SAT, String NGUOI_LIEN_HE, String SDT, String DIA_CHI_CUA_HANG, String KINH_DOANH_ALP, String NHAP_HANG_NPP, String TONG_SAN_LUONG_THANG, String HANG_ALP_TI_LE, String MAU_SAC_TI_LE, String SAN_PHAM_CHU_LUC, String NHAN_XINGFA_KD, String NHAN_THONG_DUNG_KD, String TONG_DT_THANG, Integer UOC_TON_KHO, String TAN_SUAT_DAT, String DON_HANG_TOI_THIEU, String TI_LE_ZINGFA_THONG_DUNG, Integer SO_NAM_HD, Integer HE_THONG_CH, Integer SL_NHAN_VIEN, String HINH_ANH_1, String HINH_ANH_2, String HINH_ANH_3, String HINH_ANH_4, String HINH_ANH_5, String TOA_DO_X, String TOA_DO_Y, String MODE, String MESSAGE_TYPE, String MESSAGE_CONTENT) {
                this.__metadata = __metadata;
                this.MA_DAI_LY = MA_DAI_LY;
                this.TEN_DL_CAP2 = TEN_DL_CAP2;
                this.TAN_SUAT = TAN_SUAT;
                this.NGAY_KHAO_SAT = NGAY_KHAO_SAT;
                this.NGUOI_LIEN_HE = NGUOI_LIEN_HE;
                this.SDT = SDT;
                this.DIA_CHI_CUA_HANG = DIA_CHI_CUA_HANG;
                this.KINH_DOANH_ALP = KINH_DOANH_ALP;
                this.NHAP_HANG_NPP = NHAP_HANG_NPP;
                this.TONG_SAN_LUONG_THANG = TONG_SAN_LUONG_THANG;
                this.HANG_ALP_TI_LE = HANG_ALP_TI_LE;
                this.MAU_SAC_TI_LE = MAU_SAC_TI_LE;
                this.SAN_PHAM_CHU_LUC = SAN_PHAM_CHU_LUC;
                this.NHAN_XINGFA_KD = NHAN_XINGFA_KD;
                this.NHAN_THONG_DUNG_KD = NHAN_THONG_DUNG_KD;
                this.TONG_DT_THANG = TONG_DT_THANG;
                this.UOC_TON_KHO = UOC_TON_KHO;
                this.TAN_SUAT_DAT = TAN_SUAT_DAT;
                this.DON_HANG_TOI_THIEU = DON_HANG_TOI_THIEU;
                this.TI_LE_ZINGFA_THONG_DUNG = TI_LE_ZINGFA_THONG_DUNG;
                this.SO_NAM_HD = SO_NAM_HD;
                this.HE_THONG_CH = HE_THONG_CH;
                this.SL_NHAN_VIEN = SL_NHAN_VIEN;
                this.HINH_ANH_1 = HINH_ANH_1;
                this.HINH_ANH_2 = HINH_ANH_2;
                this.HINH_ANH_3 = HINH_ANH_3;
                this.HINH_ANH_4 = HINH_ANH_4;
                this.HINH_ANH_5 = HINH_ANH_5;
                this.TOA_DO_X = TOA_DO_X;
                this.TOA_DO_Y = TOA_DO_Y;
                this.MODE = MODE;
                this.MESSAGE_TYPE = MESSAGE_TYPE;
                this.MESSAGE_CONTENT = MESSAGE_CONTENT;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getMA_DAI_LY() {
                return MA_DAI_LY;
            }

            public void setMA_DAI_LY(String MA_DAI_LY) {
                this.MA_DAI_LY = MA_DAI_LY;
            }

            public String getTEN_DL_CAP2() {
                return TEN_DL_CAP2;
            }

            public void setTEN_DL_CAP2(String TEN_DL_CAP2) {
                this.TEN_DL_CAP2 = TEN_DL_CAP2;
            }

            public String getTAN_SUAT() {
                return TAN_SUAT;
            }

            public void setTAN_SUAT(String TAN_SUAT) {
                this.TAN_SUAT = TAN_SUAT;
            }

            public String getNGAY_KHAO_SAT() {
                return NGAY_KHAO_SAT;
            }

            public void setNGAY_KHAO_SAT(String NGAY_KHAO_SAT) {
                this.NGAY_KHAO_SAT = NGAY_KHAO_SAT;
            }

            public String getNGUOI_LIEN_HE() {
                return NGUOI_LIEN_HE;
            }

            public void setNGUOI_LIEN_HE(String NGUOI_LIEN_HE) {
                this.NGUOI_LIEN_HE = NGUOI_LIEN_HE;
            }

            public String getSDT() {
                return SDT;
            }

            public void setSDT(String SDT) {
                this.SDT = SDT;
            }

            public String getDIA_CHI_CUA_HANG() {
                return DIA_CHI_CUA_HANG;
            }

            public void setDIA_CHI_CUA_HANG(String DIA_CHI_CUA_HANG) {
                this.DIA_CHI_CUA_HANG = DIA_CHI_CUA_HANG;
            }

            public String getKINH_DOANH_ALP() {
                return KINH_DOANH_ALP;
            }

            public void setKINH_DOANH_ALP(String KINH_DOANH_ALP) {
                this.KINH_DOANH_ALP = KINH_DOANH_ALP;
            }

            public String getNHAP_HANG_NPP() {
                return NHAP_HANG_NPP;
            }

            public void setNHAP_HANG_NPP(String NHAP_HANG_NPP) {
                this.NHAP_HANG_NPP = NHAP_HANG_NPP;
            }

            public String getTONG_SAN_LUONG_THANG() {
                return TONG_SAN_LUONG_THANG;
            }

            public void setTONG_SAN_LUONG_THANG(String TONG_SAN_LUONG_THANG) {
                this.TONG_SAN_LUONG_THANG = TONG_SAN_LUONG_THANG;
            }

            public String getHANG_ALP_TI_LE() {
                return HANG_ALP_TI_LE;
            }

            public void setHANG_ALP_TI_LE(String HANG_ALP_TI_LE) {
                this.HANG_ALP_TI_LE = HANG_ALP_TI_LE;
            }

            public String getMAU_SAC_TI_LE() {
                return MAU_SAC_TI_LE;
            }

            public void setMAU_SAC_TI_LE(String MAU_SAC_TI_LE) {
                this.MAU_SAC_TI_LE = MAU_SAC_TI_LE;
            }

            public String getSAN_PHAM_CHU_LUC() {
                return SAN_PHAM_CHU_LUC;
            }

            public void setSAN_PHAM_CHU_LUC(String SAN_PHAM_CHU_LUC) {
                this.SAN_PHAM_CHU_LUC = SAN_PHAM_CHU_LUC;
            }

            public String getNHAN_XINGFA_KD() {
                return NHAN_XINGFA_KD;
            }

            public void setNHAN_XINGFA_KD(String NHAN_XINGFA_KD) {
                this.NHAN_XINGFA_KD = NHAN_XINGFA_KD;
            }

            public String getNHAN_THONG_DUNG_KD() {
                return NHAN_THONG_DUNG_KD;
            }

            public void setNHAN_THONG_DUNG_KD(String NHAN_THONG_DUNG_KD) {
                this.NHAN_THONG_DUNG_KD = NHAN_THONG_DUNG_KD;
            }

            public String getTONG_DT_THANG() {
                return TONG_DT_THANG;
            }

            public void setTONG_DT_THANG(String TONG_DT_THANG) {
                this.TONG_DT_THANG = TONG_DT_THANG;
            }

            public Integer getUOC_TON_KHO() {
                return UOC_TON_KHO;
            }

            public void setUOC_TON_KHO(Integer UOC_TON_KHO) {
                this.UOC_TON_KHO = UOC_TON_KHO;
            }

            public String getTAN_SUAT_DAT() {
                return TAN_SUAT_DAT;
            }

            public void setTAN_SUAT_DAT(String TAN_SUAT_DAT) {
                this.TAN_SUAT_DAT = TAN_SUAT_DAT;
            }

            public String getDON_HANG_TOI_THIEU() {
                return DON_HANG_TOI_THIEU;
            }

            public void setDON_HANG_TOI_THIEU(String DON_HANG_TOI_THIEU) {
                this.DON_HANG_TOI_THIEU = DON_HANG_TOI_THIEU;
            }

            public String getTI_LE_ZINGFA_THONG_DUNG() {
                return TI_LE_ZINGFA_THONG_DUNG;
            }

            public void setTI_LE_ZINGFA_THONG_DUNG(String TI_LE_ZINGFA_THONG_DUNG) {
                this.TI_LE_ZINGFA_THONG_DUNG = TI_LE_ZINGFA_THONG_DUNG;
            }

            public Integer getSO_NAM_HD() {
                return SO_NAM_HD;
            }

            public void setSO_NAM_HD(Integer SO_NAM_HD) {
                this.SO_NAM_HD = SO_NAM_HD;
            }

            public Integer getHE_THONG_CH() {
                return HE_THONG_CH;
            }

            public void setHE_THONG_CH(Integer HE_THONG_CH) {
                this.HE_THONG_CH = HE_THONG_CH;
            }

            public Integer getSL_NHAN_VIEN() {
                return SL_NHAN_VIEN;
            }

            public void setSL_NHAN_VIEN(Integer SL_NHAN_VIEN) {
                this.SL_NHAN_VIEN = SL_NHAN_VIEN;
            }

            public String getHINH_ANH_1() {
                return HINH_ANH_1;
            }

            public void setHINH_ANH_1(String HINH_ANH_1) {
                this.HINH_ANH_1 = HINH_ANH_1;
            }

            public String getHINH_ANH_2() {
                return HINH_ANH_2;
            }

            public void setHINH_ANH_2(String HINH_ANH_2) {
                this.HINH_ANH_2 = HINH_ANH_2;
            }

            public String getHINH_ANH_3() {
                return HINH_ANH_3;
            }

            public void setHINH_ANH_3(String HINH_ANH_3) {
                this.HINH_ANH_3 = HINH_ANH_3;
            }

            public String getHINH_ANH_4() {
                return HINH_ANH_4;
            }

            public void setHINH_ANH_4(String HINH_ANH_4) {
                this.HINH_ANH_4 = HINH_ANH_4;
            }

            public String getHINH_ANH_5() {
                return HINH_ANH_5;
            }

            public void setHINH_ANH_5(String HINH_ANH_5) {
                this.HINH_ANH_5 = HINH_ANH_5;
            }

            public String getTOA_DO_X() {
                return TOA_DO_X;
            }

            public void setTOA_DO_X(String TOA_DO_X) {
                this.TOA_DO_X = TOA_DO_X;
            }

            public String getTOA_DO_Y() {
                return TOA_DO_Y;
            }

            public void setTOA_DO_Y(String TOA_DO_Y) {
                this.TOA_DO_Y = TOA_DO_Y;
            }

            public String getMODE() {
                return MODE;
            }

            public void setMODE(String MODE) {
                this.MODE = MODE;
            }

            public String getMESSAGE_TYPE() {
                return MESSAGE_TYPE;
            }

            public void setMESSAGE_TYPE(String MESSAGE_TYPE) {
                this.MESSAGE_TYPE = MESSAGE_TYPE;
            }

            public String getMESSAGE_CONTENT() {
                return MESSAGE_CONTENT;
            }

            public void setMESSAGE_CONTENT(String MESSAGE_CONTENT) {
                this.MESSAGE_CONTENT = MESSAGE_CONTENT;
            }


            @Override
            public String toString() {
                return "Entry{" +
                        "__metadata=" + __metadata +
                        ", MA_DAI_LY='" + MA_DAI_LY + '\'' +
                        ", TEN_DL_CAP2='" + TEN_DL_CAP2 + '\'' +
                        ", TAN_SUAT='" + TAN_SUAT + '\'' +
                        ", NGAY_KHAO_SAT='" + NGAY_KHAO_SAT + '\'' +
                        ", NGUOI_LIEN_HE='" + NGUOI_LIEN_HE + '\'' +
                        ", SDT='" + SDT + '\'' +
                        ", DIA_CHI_CUA_HANG='" + DIA_CHI_CUA_HANG + '\'' +
                        ", KINH_DOANH_ALP='" + KINH_DOANH_ALP + '\'' +
                        ", NHAP_HANG_NPP='" + NHAP_HANG_NPP + '\'' +
                        ", TONG_SAN_LUONG_THANG='" + TONG_SAN_LUONG_THANG + '\'' +
                        ", HANG_ALP_TI_LE='" + HANG_ALP_TI_LE + '\'' +
                        ", MAU_SAC_TI_LE='" + MAU_SAC_TI_LE + '\'' +
                        ", SAN_PHAM_CHU_LUC='" + SAN_PHAM_CHU_LUC + '\'' +
                        ", NHAN_XINGFA_KD='" + NHAN_XINGFA_KD + '\'' +
                        ", NHAN_THONG_DUNG_KD='" + NHAN_THONG_DUNG_KD + '\'' +
                        ", TONG_DT_THANG='" + TONG_DT_THANG + '\'' +
                        ", UOC_TON_KHO=" + UOC_TON_KHO +
                        ", TAN_SUAT_DAT='" + TAN_SUAT_DAT + '\'' +
                        ", DON_HANG_TOI_THIEU='" + DON_HANG_TOI_THIEU + '\'' +
                        ", TI_LE_ZINGFA_THONG_DUNG='" + TI_LE_ZINGFA_THONG_DUNG + '\'' +
                        ", SO_NAM_HD=" + SO_NAM_HD +
                        ", HE_THONG_CH=" + HE_THONG_CH +
                        ", SL_NHAN_VIEN=" + SL_NHAN_VIEN +
                        ", HINH_ANH_1='" + HINH_ANH_1 + '\'' +
                        ", HINH_ANH_2='" + HINH_ANH_2 + '\'' +
                        ", HINH_ANH_3='" + HINH_ANH_3 + '\'' +
                        ", HINH_ANH_4='" + HINH_ANH_4 + '\'' +
                        ", HINH_ANH_5='" + HINH_ANH_5 + '\'' +
                        ", TOA_DO_X='" + TOA_DO_X + '\'' +
                        ", TOA_DO_Y='" + TOA_DO_Y + '\'' +
                        ", MODE='" + MODE + '\'' +
                        ", MESSAGE_TYPE='" + MESSAGE_TYPE + '\'' +
                        ", MESSAGE_CONTENT='" + MESSAGE_CONTENT + '\'' +
                        '}';
            }
        }

    }

}
