package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class CustomerDebtRatio {

    @JsonProperty("d")
    private Data d;

    public CustomerDebtRatio(){}

    public CustomerDebtRatio(Data d){this.d = d;}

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

            @JsonProperty("Opsum")
            private String Opsum;

            @JsonProperty("Gsaldd")
            private String Gsaldd;

            @JsonProperty("Rast1")
            private String Rast1;

            @JsonProperty("Rast2")
            private String Rast2;

            @JsonProperty("Rast3")
            private String Rast3;

            @JsonProperty("Rast4")
            private String Rast4;

            @JsonProperty("Rast5")
            private String Rast5;

            @JsonProperty("Rast6")
            private String Rast6;

            @JsonProperty("Kunnr")
            private String Kunnr;

            @JsonProperty("Bukrs")
            private String Bukrs;

            public Entry() {
            }

            public Entry(MetaData __metadata, String opsum, String gsaldd, String rast1, String rast2, String rast3, String rast4, String rast5, String rast6, String kunnr, String bukrs) {
                this.__metadata = __metadata;
                Opsum = opsum;
                Gsaldd = gsaldd;
                Rast1 = rast1;
                Rast2 = rast2;
                Rast3 = rast3;
                Rast4 = rast4;
                Rast5 = rast5;
                Rast6 = rast6;
                Kunnr = kunnr;
                Bukrs = bukrs;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getOpsum() {
                return Opsum;
            }

            public void setOpsum(String opsum) {
                Opsum = opsum;
            }

            public String getGsaldd() {
                return Gsaldd;
            }

            public void setGsaldd(String gsaldd) {
                Gsaldd = gsaldd;
            }

            public String getRast1() {
                return Rast1;
            }

            public void setRast1(String rast1) {
                Rast1 = rast1;
            }

            public String getRast2() {
                return Rast2;
            }

            public void setRast2(String rast2) {
                Rast2 = rast2;
            }

            public String getRast3() {
                return Rast3;
            }

            public void setRast3(String rast3) {
                Rast3 = rast3;
            }

            public String getRast4() {
                return Rast4;
            }

            public void setRast4(String rast4) {
                Rast4 = rast4;
            }

            public String getRast5() {
                return Rast5;
            }

            public void setRast5(String rast5) {
                Rast5 = rast5;
            }

            public String getRast6() {
                return Rast6;
            }

            public void setRast6(String rast6) {
                Rast6 = rast6;
            }

            public String getKunnr() {
                return Kunnr;
            }

            public void setKunnr(String kunnr) {
                Kunnr = kunnr;
            }

            public String getBukrs() {
                return Bukrs;
            }

            public void setBukrs(String bukrs) {
                Bukrs = bukrs;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", Opsum='" + Opsum + '\'' +
                ", Gsaldd='" + Gsaldd + '\'' +
                ", Rast1='" + Rast1 + '\'' +
                ", Rast2='" + Rast2 + '\'' +
                ", Rast3='" + Rast3 + '\'' +
                ", Rast4='" + Rast4 + '\'' +
                ", Rast5='" + Rast5 + '\'' +
                ", Rast6='" + Rast6 + '\'' +
                ", Kunnr='" + Kunnr + '\'' +
                ", Bukrs='" + Bukrs + '\'' +
                '}';
            }

        }

    }

}
