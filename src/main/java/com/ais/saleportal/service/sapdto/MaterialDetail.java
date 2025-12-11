package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class MaterialDetail {

    @JsonProperty("d")
    private Data d;

    public MaterialDetail(){}

    public MaterialDetail(Data d){this.d = d;}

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

            @JsonProperty("Plant")
            private String Plant;

            @JsonProperty("SalesOrganization")
            private String SalesOrganization;

            @JsonProperty("DistributionChannel")
            private String DistributionChannel;

            @JsonProperty("Division")
            private String Division;

            @JsonProperty("Customer")
            private String Customer;

            @JsonProperty("SalesDoctype")
            private String SalesDoctype;

            @JsonProperty("Material")
            private String Material;

            @JsonProperty("MaterialName")
            private String MaterialName;

            @JsonProperty("UnitofMeasure")
            private String UnitofMeasure;

            @JsonProperty("Quantity")
            private String Quantity;

            @JsonProperty("Currency")
            private String Currency;

            @JsonProperty("NetPrice")
            private String NetPrice;

            @JsonProperty("NetValue")
            private String NetValue;

            @JsonProperty("StockQty")
            private String StockQty;

            @JsonProperty("Weight")
            private String Weight;

            @JsonProperty("WeightUnit")
            private String WeightUnit;

            @JsonProperty("BaseUnit")
            private String BaseUnit;

            @JsonProperty("Message")
            private String Message;

            @JsonProperty("MinimumOrderQty")
            private String MinimumOrderQty;

            @JsonProperty("TaxAmount")
            private String TaxAmount;

            @JsonProperty("TaxPercent")
            private String TaxPercent;

            @JsonProperty("ProductStatus")
            private String ProductStatus;


            // hqduy: update DTO
            @JsonProperty("RelationType")
            private String relationType;


            public Entry() {
            }

            public String getRelationType() {return relationType;}

            public void setRelationType(String relationType) {this.relationType = relationType;}

            public Entry(MetaData __metadata,
                         String plant,
                         String salesOrganization,
                         String distributionChannel,
                         String division,
                         String customer,
                         String salesDoctype,
                         String material,
                         String materialName,
                         String unitofMeasure,
                         String quantity,
                         String currency,
                         String netPrice,
                         String netValue,
                         String stockQty,
                         String weight,
                         String weightUnit,
                         String baseUnit,
                         String message,
                         String minimumOrderQty,
                         String taxAmount,
                         String taxPercent,
                         String productStatus,
                         String relationType
                         ) {
                this.__metadata = __metadata;
                Plant = plant;
                SalesOrganization = salesOrganization;
                DistributionChannel = distributionChannel;
                Division = division;
                Customer = customer;
                SalesDoctype = salesDoctype;
                Material = material;
                MaterialName = materialName;
                UnitofMeasure = unitofMeasure;
                Quantity = quantity;
                Currency = currency;
                NetPrice = netPrice;
                NetValue = netValue;
                StockQty = stockQty;
                Weight = weight;
                WeightUnit = weightUnit;
                BaseUnit = baseUnit;
                Message = message;
                MinimumOrderQty = minimumOrderQty;
                TaxAmount = taxAmount;
                TaxPercent = taxPercent;
                ProductStatus = productStatus;
                this.relationType=relationType;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getPlant() {
                return Plant;
            }

            public void setPlant(String plant) {
                Plant = plant;
            }

            public String getSalesOrganization() {
                return SalesOrganization;
            }

            public void setSalesOrganization(String salesOrganization) {
                SalesOrganization = salesOrganization;
            }

            public String getDistributionChannel() {
                return DistributionChannel;
            }

            public void setDistributionChannel(String distributionChannel) {
                DistributionChannel = distributionChannel;
            }

            public String getDivision() {
                return Division;
            }

            public void setDivision(String division) {
                Division = division;
            }

            public String getCustomer() {
                return Customer;
            }

            public void setCustomer(String customer) {
                Customer = customer;
            }

            public String getSalesDoctype() {
                return SalesDoctype;
            }

            public void setSalesDoctype(String salesDoctype) {
                SalesDoctype = salesDoctype;
            }

            public String getMaterial() {
                return Material;
            }

            public void setMaterial(String material) {
                Material = material;
            }

            public String getMaterialName() {
                return MaterialName;
            }

            public void setMaterialName(String materialName) {
                MaterialName = materialName;
            }

            public String getUnitofMeasure() {
                return UnitofMeasure;
            }

            public void setUnitofMeasure(String unitofMeasure) {
                UnitofMeasure = unitofMeasure;
            }

            public String getQuantity() {
                return Quantity;
            }

            public void setQuantity(String quantity) {
                Quantity = quantity;
            }

            public String getCurrency() {
                return Currency;
            }

            public void setCurrency(String currency) {
                Currency = currency;
            }

            public String getNetPrice() {
                return NetPrice;
            }

            public void setNetPrice(String netPrice) {
                NetPrice = netPrice;
            }

            public String getNetValue() {
                return NetValue;
            }

            public void setNetValue(String netValue) {
                NetValue = netValue;
            }

            public String getStockQty() {
                return StockQty;
            }

            public void setStockQty(String stockQty) {
                StockQty = stockQty;
            }

            public String getWeight() {
                return Weight;
            }

            public void setWeight(String weight) {
                Weight = weight;
            }

            public String getWeightUnit() {
                return WeightUnit;
            }

            public void setWeightUnit(String weightUnit) {
                WeightUnit = weightUnit;
            }

            public String getBaseUnit() {
                return BaseUnit;
            }

            public void setBaseUnit(String baseUnit) {
                BaseUnit = baseUnit;
            }

            public String getMessage() {
                return Message;
            }

            public void setMessage(String message) {
                Message = message;
            }

            public String getMinimumOrderQty() {
                return MinimumOrderQty;
            }

            public void setMinimumOrderQty(String minimumOrderQty) {
                MinimumOrderQty = minimumOrderQty;
            }

            public String getTaxAmount() {
                return TaxAmount;
            }

            public void setTaxAmount(String taxAmount) {
                TaxAmount = taxAmount;
            }

            public String getTaxPercent() {
                return TaxPercent;
            }

            public void setTaxPercent(String taxPercent) {
                TaxPercent = taxPercent;
            }

            public String getProductStatus() {
                return ProductStatus;
            }

            public void setProductStatus(String productStatus) {
                ProductStatus = productStatus;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", Plant='" + Plant + '\'' +
                ", SalesOrganization='" + SalesOrganization + '\'' +
                ", DistributionChannel='" + DistributionChannel + '\'' +
                ", Division='" + Division + '\'' +
                ", Customer='" + Customer + '\'' +
                ", SalesDoctype='" + SalesDoctype + '\'' +
                ", Material='" + Material + '\'' +
                ", MaterialName='" + MaterialName + '\'' +
                ", UnitofMeasure='" + UnitofMeasure + '\'' +
                ", Quantity='" + Quantity + '\'' +
                ", Currency='" + Currency + '\'' +
                ", NetPrice='" + NetPrice + '\'' +
                ", NetValue='" + NetValue + '\'' +
                ", StockQty='" + StockQty + '\'' +
                ", Weight='" + Weight + '\'' +
                ", WeightUnit='" + WeightUnit + '\'' +
                ", BaseUnit='" + BaseUnit + '\'' +
                ", Message='" + Message + '\'' +
                ", MinimumOrderQty='" + MinimumOrderQty + '\'' +
                ", TaxAmount='" + TaxAmount + '\'' +
                ", TaxPercent='" + TaxPercent + '\'' +
                ", ProductStatus='" + ProductStatus + '\'' +
                '}';
            }
        }

    }

}