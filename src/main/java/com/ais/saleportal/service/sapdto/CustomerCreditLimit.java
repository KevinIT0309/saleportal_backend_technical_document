package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class CustomerCreditLimit {

    @JsonProperty("d")
    private Data d;

    public CustomerCreditLimit(){}

    public CustomerCreditLimit(Data d){this.d = d;}

    public Data getData(){
        return this.d;
    }
    public void setData(Data d){
        this.d = d;
    }

    public static class Data {

        @JsonProperty("results")
        private List<Entry> results = new ArrayList<>();

        public Data(){
        }
        public Data(List<Entry> results){
            this.results = results;
        }

        // =-=-=-= Getter =-=-=-= //
        public List<Entry> getResults(){
            return this.results;
        }
        // =-=-=-= Setter =-=-=-= //
        public void setResult(List<Entry> results){
            this.results = results;
        }

        public static class Entry {

            @JsonProperty("__metadata")
            private MetaData __metadata;

            @JsonProperty("Descrip")
            private String Descrip;// Customer Name

            @JsonProperty("CreditSgmnt")
            private String CreditSgmnt;// Credit Segment

            @JsonProperty("Icon")
            private String Icon;// Icon

            @JsonProperty("CreditLimit")
            private String CreditLimit;// Credit Limit

            @JsonProperty("Currency")
            private String Currency;// Currency

            @JsonProperty("Amount")
            private String Amount;// Credit Exposure

            @JsonProperty("CreditLimitUsed")
            private String CreditLimitUsed;// Utilization%

            @JsonProperty("CreditLimitUsedw")
            private String CreditLimitUsedw;// Exposure amount

            @JsonProperty("RiskClass")
            private String RiskClass;// Risk Class

            @JsonProperty("HorizonDays")
            private String HorizonDays;// Credit Horizon Days

            public Entry() {
            }

            public Entry(MetaData __metadata, String descrip, String creditSgmnt, String icon, String creditLimit, String currency, String amount, String creditLimitUsed, String creditLimitUsedw, String riskClass, String horizonDays) {
                this.__metadata = __metadata;
                Descrip = descrip;
                CreditSgmnt = creditSgmnt;
                Icon = icon;
                CreditLimit = creditLimit;
                Currency = currency;
                Amount = amount;
                CreditLimitUsed = creditLimitUsed;
                CreditLimitUsedw = creditLimitUsedw;
                RiskClass = riskClass;
                HorizonDays = horizonDays;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getDescrip() {
                return Descrip;
            }

            public void setDescrip(String descrip) {
                Descrip = descrip;
            }

            public String getCreditSgmnt() {
                return CreditSgmnt;
            }

            public void setCreditSgmnt(String creditSgmnt) {
                CreditSgmnt = creditSgmnt;
            }

            public String getIcon() {
                return Icon;
            }

            public void setIcon(String icon) {
                Icon = icon;
            }

            public String getCreditLimit() {
                return CreditLimit;
            }

            public void setCreditLimit(String creditLimit) {
                CreditLimit = creditLimit;
            }

            public String getCurrency() {
                return Currency;
            }

            public void setCurrency(String currency) {
                Currency = currency;
            }

            public String getAmount() {
                return Amount;
            }

            public void setAmount(String amount) {
                Amount = amount;
            }

            public String getCreditLimitUsed() {
                return CreditLimitUsed;
            }

            public void setCreditLimitUsed(String creditLimitUsed) {
                CreditLimitUsed = creditLimitUsed;
            }

            public String getCreditLimitUsedw() {
                return CreditLimitUsedw;
            }

            public void setCreditLimitUsedw(String creditLimitUsedw) {
                CreditLimitUsedw = creditLimitUsedw;
            }

            public String getRiskClass() {
                return RiskClass;
            }

            public void setRiskClass(String riskClass) {
                RiskClass = riskClass;
            }

            public String getHorizonDays() {
                return HorizonDays;
            }

            public void setHorizonDays(String horizonDays) {
                HorizonDays = horizonDays;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", Descrip='" + Descrip + '\'' +
                ", CreditSgmnt='" + CreditSgmnt + '\'' +
                ", Icon='" + Icon + '\'' +
                ", CreditLimit='" + CreditLimit + '\'' +
                ", Currency='" + Currency + '\'' +
                ", Amount='" + Amount + '\'' +
                ", CreditLimitUsed='" + CreditLimitUsed + '\'' +
                ", CreditLimitUsedw='" + CreditLimitUsedw + '\'' +
                ", RiskClass='" + RiskClass + '\'' +
                ", HorizonDays='" + HorizonDays + '\'' +
                '}';
            }
        }

    }

}
