package com.ais.saleportal.dto.response;

import com.ais.saleportal.service.sapdto.CustomerCreditLimit;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EconomicInformationResponseDTO {

    private CustomerCreditLimit customerCreditLimit;
    private CustomerDebtRatio customerDebtRatio;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CustomerCreditLimit {

        @JsonProperty("Customer_Name")
        private String Descrip;

        @JsonProperty("Credit_Segment")
        private String CreditSgmnt;

        @JsonProperty("Icon")
        private String Icon;

        @JsonProperty("Credit_Limit")
        private String CreditLimit;

        @JsonProperty("Currency")
        private String Currency;

        @JsonProperty("Credit_Exposure")
        private String Amount;

        @JsonProperty("Utilization")
        private String CreditLimitUsed;

        @JsonProperty("Exposure_Amount")
        private String CreditLimitUsedw;

        @JsonProperty("Risk_Class")
        private String RiskClass;

        @JsonProperty("HorizonDays")
        private String HorizonDays;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CustomerDebtRatio {
        @JsonProperty("Tong_No")
        private String Opsum;

        @JsonProperty("Trong_Thoi_Han_Thanh_Toan")
        private String Rast1;

        @JsonProperty("Less_30")
        private String Rast2;

        @JsonProperty("Less_60")
        private String Rast3;

        @JsonProperty("Less_90")
        private String Rast4;

        @JsonProperty("Less_180")
        private String Rast5;

        @JsonProperty("More_180")
        private String Rast6;

    }
}
