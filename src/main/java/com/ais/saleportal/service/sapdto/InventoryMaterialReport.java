package com.ais.saleportal.service.sapdto;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class InventoryMaterialReport {

    @JsonProperty("d")
    private Data d;

    public InventoryMaterialReport(){}

    public InventoryMaterialReport(Data d){this.d = d;}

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

            @JsonProperty("Matnr")
            private String Matnr;// Material
            @JsonProperty("Maktx")
            private String Maktx;// Material description
            @JsonProperty("Werks")
            private String Werks;// Plant
            @JsonProperty("Name1")
            private String Name1;// Name 1
            @JsonProperty("Lgort")
            private String Lgort;// Storage location
            @JsonProperty("Lgobe")
            private String Lgobe;// Descr. of Storage Loc.
            @JsonProperty("Mtart")
            private String Mtart;// Material type
            @JsonProperty("Matkl")
            private String Matkl;// Material Group
            @JsonProperty("Labst")
            private String Labst;// Unrestricted
            @JsonProperty("Meins")
            private String Meins;// Base Unit of Measure
            @JsonProperty("Cwm_labst")
            private String Cwm_labst;// Unrestricted
            @JsonProperty("Cwm_meins")
            private String Cwm_meins;// Parallel UoM
            @JsonProperty("Zlabst")
            private String Zlabst;// Unrestricted (Bo)

            public Entry() {
            }

            public Entry(MetaData __metadata, String matnr, String maktx, String werks, String name1, String lgort, String lgobe, String mtart, String matkl, String labst, String meins, String cwm_labst, String cwm_meins, String zlabst) {
                this.__metadata = __metadata;
                Matnr = matnr;
                Maktx = maktx;
                Werks = werks;
                Name1 = name1;
                Lgort = lgort;
                Lgobe = lgobe;
                Mtart = mtart;
                Matkl = matkl;
                Labst = labst;
                Meins = meins;
                Cwm_labst = cwm_labst;
                Cwm_meins = cwm_meins;
                Zlabst = zlabst;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getMatnr() {
                return Matnr;
            }

            public void setMatnr(String matnr) {
                Matnr = matnr;
            }

            public String getMaktx() {
                return Maktx;
            }

            public void setMaktx(String maktx) {
                Maktx = maktx;
            }

            public String getWerks() {
                return Werks;
            }

            public void setWerks(String werks) {
                Werks = werks;
            }

            public String getName1() {
                return Name1;
            }

            public void setName1(String name1) {
                Name1 = name1;
            }

            public String getLgort() {
                return Lgort;
            }

            public void setLgort(String lgort) {
                Lgort = lgort;
            }

            public String getLgobe() {
                return Lgobe;
            }

            public void setLgobe(String lgobe) {
                Lgobe = lgobe;
            }

            public String getMtart() {
                return Mtart;
            }

            public void setMtart(String mtart) {
                Mtart = mtart;
            }

            public String getMatkl() {
                return Matkl;
            }

            public void setMatkl(String matkl) {
                Matkl = matkl;
            }

            public String getLabst() {
                return Labst;
            }

            public void setLabst(String labst) {
                Labst = labst;
            }

            public String getMeins() {
                return Meins;
            }

            public void setMeins(String meins) {
                Meins = meins;
            }

            public String getCwm_labst() {
                return Cwm_labst;
            }

            public void setCwm_labst(String cwm_labst) {
                Cwm_labst = cwm_labst;
            }

            public String getCwm_meins() {
                return Cwm_meins;
            }

            public void setCwm_meins(String cwm_meins) {
                Cwm_meins = cwm_meins;
            }

            public String getZlabst() {
                return Zlabst;
            }

            public void setZlabst(String zlabst) {
                Zlabst = zlabst;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", Matnr='" + Matnr + '\'' +
                ", Maktx='" + Maktx + '\'' +
                ", Werks='" + Werks + '\'' +
                ", Name1='" + Name1 + '\'' +
                ", Lgort='" + Lgort + '\'' +
                ", Lgobe='" + Lgobe + '\'' +
                ", Mtart='" + Mtart + '\'' +
                ", Matkl='" + Matkl + '\'' +
                ", Labst='" + Labst + '\'' +
                ", Meins='" + Meins + '\'' +
                ", Cwm_labst='" + Cwm_labst + '\'' +
                ", Cwm_meins='" + Cwm_meins + '\'' +
                ", Zlabst='" + Zlabst + '\'' +
                '}';
            }

        }

    }


}
