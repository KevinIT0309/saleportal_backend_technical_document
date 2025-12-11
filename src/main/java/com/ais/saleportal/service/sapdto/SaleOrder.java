package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2022 AIS company  *
 **********************/
public class SaleOrder {

    @JsonProperty("d")
    private Data d;

    public SaleOrder(){}

    public SaleOrder(Data d){this.d = d;}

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

            @JsonProperty("OrderNumber")
            private String OrderNumber;

            @JsonProperty("SAPOrderNumber")
            private String SAPOrderNumber;

            @JsonProperty("Role")
            private String Role;

            @JsonProperty("Customer")
            private String Customer;

            @JsonProperty("CustomerName")
            private String CustomerName;

            @JsonProperty("OrderDate")
            private String OrderDate;

            @JsonProperty("DeliveryDate")
            private String DeliveryDate;

            @JsonProperty("ShipToParty")
            private String ShipToParty;

            @JsonProperty("ShipToName")
            private String ShipToName;

            @JsonProperty("ShipToAddress")
            private String ShipToAddress;

            // remove soon
            @JsonProperty("SalesOrg")
            private String SalesOrg;
            @JsonProperty("DistributionChannel")
            private String DistributionChannel;
            @JsonProperty("Division")
            private String Division;
            @JsonProperty("OrderType")
            private String OrderType;
            // remove soon

            @JsonProperty("Status")
            private String Status;

            @JsonProperty("StatusText")
            private String StatusText;

            @JsonProperty("TotalAmount")
            private String TotalAmount;

            @JsonProperty("TaxAmount")
            private String TaxAmount;

            @JsonProperty("TotalPrice")
            private String TotalPrice;

            @JsonProperty("Currency")
            private String Currency;

            @JsonProperty("TotalWeight")
            private String TotalWeight;

            @JsonProperty("WeightUnit")
            private String WeightUnit;

            @JsonProperty("OrderUnit")
            private String OrderUnit;

            @JsonProperty("Note")
            private String Note;

            @JsonProperty("RejectReason")
            private String RejectReason;

            @JsonProperty("FeUserId")
            private String FeUserId;

            @JsonProperty("CreatedDate")
            private String CreatedDate;

            @JsonProperty("CreatedBy")
            private String CreatedBy;

            @JsonProperty("ChangedDate")
            private String ChangedDate;

            @JsonProperty("ChangedBy")
            private String ChangedBy;

            public Entry() {
            }


            public Entry(MetaData __metadata, String orderNumber, String SAPOrderNumber, String role, String customer, String customerName, String orderDate, String deliveryDate, String shipToParty, String shipToName, String shipToAddress, String salesOrg, String distributionChannel, String division, String orderType, String status, String statusText, String totalAmount, String taxAmount, String totalPrice, String currency, String totalWeight, String weightUnit, String orderUnit, String note, String rejectReason, String feUserId, String createdDate, String createdBy, String changedDate, String changedBy) {
                this.__metadata = __metadata;
                OrderNumber = orderNumber;
                this.SAPOrderNumber = SAPOrderNumber;
                Role = role;
                Customer = customer;
                CustomerName = customerName;
                OrderDate = orderDate;
                DeliveryDate = deliveryDate;
                ShipToParty = shipToParty;
                ShipToName = shipToName;
                ShipToAddress = shipToAddress;
                SalesOrg = salesOrg;
                DistributionChannel = distributionChannel;
                Division = division;
                OrderType = orderType;
                Status = status;
                StatusText = statusText;
                TotalAmount = totalAmount;
                TaxAmount = taxAmount;
                TotalPrice = totalPrice;
                Currency = currency;
                TotalWeight = totalWeight;
                WeightUnit = weightUnit;
                OrderUnit = orderUnit;
                Note = note;
                RejectReason = rejectReason;
                FeUserId = feUserId;
                CreatedDate = createdDate;
                CreatedBy = createdBy;
                ChangedDate = changedDate;
                ChangedBy = changedBy;
            }

            public MetaData get__metadata() {
                return __metadata;
            }

            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getOrderNumber() {
                return OrderNumber;
            }

            public void setOrderNumber(String orderNumber) {
                OrderNumber = orderNumber;
            }

            public String getSAPOrderNumber() {
                return SAPOrderNumber;
            }

            public void setSAPOrderNumber(String SAPOrderNumber) {
                this.SAPOrderNumber = SAPOrderNumber;
            }

            public String getRole() {
                return Role;
            }

            public void setRole(String role) {
                Role = role;
            }

            public String getCustomer() {
                return Customer;
            }

            public void setCustomer(String customer) {
                Customer = customer;
            }

            public String getCustomerName() {
                return CustomerName;
            }

            public void setCustomerName(String customerName) {
                CustomerName = customerName;
            }

            public String getOrderDate() {
                return OrderDate;
            }

            public void setOrderDate(String orderDate) {
                OrderDate = orderDate;
            }

            public String getDeliveryDate() {
                return DeliveryDate;
            }

            public void setDeliveryDate(String deliveryDate) {
                DeliveryDate = deliveryDate;
            }

            public String getShipToParty() {
                return ShipToParty;
            }

            public void setShipToParty(String shipToParty) {
                ShipToParty = shipToParty;
            }

            public String getShipToName() {
                return ShipToName;
            }

            public void setShipToName(String shipToName) {
                ShipToName = shipToName;
            }

            public String getShipToAddress() {
                return ShipToAddress;
            }

            public void setShipToAddress(String shipToAddress) {
                ShipToAddress = shipToAddress;
            }

            public String getSalesOrg() {
                return SalesOrg;
            }

            public void setSalesOrg(String salesOrg) {
                SalesOrg = salesOrg;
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

            public String getOrderType() {
                return OrderType;
            }

            public void setOrderType(String orderType) {
                OrderType = orderType;
            }

            public String getStatus() {
                return Status;
            }

            public void setStatus(String status) {
                Status = status;
            }

            public String getStatusText() {
                return StatusText;
            }

            public void setStatusText(String statusText) {
                StatusText = statusText;
            }

            public String getTotalAmount() {
                return TotalAmount;
            }

            public void setTotalAmount(String totalAmount) {
                TotalAmount = totalAmount;
            }

            public String getTaxAmount() {
                return TaxAmount;
            }

            public void setTaxAmount(String taxAmount) {
                TaxAmount = taxAmount;
            }

            public String getTotalPrice() {
                return TotalPrice;
            }

            public void setTotalPrice(String totalPrice) {
                TotalPrice = totalPrice;
            }

            public String getCurrency() {
                return Currency;
            }

            public void setCurrency(String currency) {
                Currency = currency;
            }

            public String getTotalWeight() {
                return TotalWeight;
            }

            public void setTotalWeight(String totalWeight) {
                TotalWeight = totalWeight;
            }

            public String getWeightUnit() {
                return WeightUnit;
            }

            public void setWeightUnit(String weightUnit) {
                WeightUnit = weightUnit;
            }

            public String getOrderUnit() {
                return OrderUnit;
            }

            public void setOrderUnit(String orderUnit) {
                OrderUnit = orderUnit;
            }

            public String getNote() {
                return Note;
            }

            public void setNote(String note) {
                Note = note;
            }

            public String getRejectReason() {
                return RejectReason;
            }

            public void setRejectReason(String rejectReason) {
                RejectReason = rejectReason;
            }

            public String getFeUserId() {
                return FeUserId;
            }

            public void setFeUserId(String feUserId) {
                FeUserId = feUserId;
            }

            public String getCreatedDate() {
                return CreatedDate;
            }

            public void setCreatedDate(String createdDate) {
                CreatedDate = createdDate;
            }

            public String getCreatedBy() {
                return CreatedBy;
            }

            public void setCreatedBy(String createdBy) {
                CreatedBy = createdBy;
            }

            public String getChangedDate() {
                return ChangedDate;
            }

            public void setChangedDate(String changedDate) {
                ChangedDate = changedDate;
            }

            public String getChangedBy() {
                return ChangedBy;
            }

            public void setChangedBy(String changedBy) {
                ChangedBy = changedBy;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", OrderNumber='" + OrderNumber + '\'' +
                ", SAPOrderNumber='" + SAPOrderNumber + '\'' +
                ", Role='" + Role + '\'' +
                ", Customer='" + Customer + '\'' +
                ", CustomerName='" + CustomerName + '\'' +
                ", OrderDate='" + OrderDate + '\'' +
                ", DeliveryDate='" + DeliveryDate + '\'' +
                ", ShipToParty='" + ShipToParty + '\'' +
                ", ShipToName='" + ShipToName + '\'' +
                ", ShipToAddress='" + ShipToAddress + '\'' +
                ", SalesOrg='" + SalesOrg + '\'' +
                ", DistributionChannel='" + DistributionChannel + '\'' +
                ", Division='" + Division + '\'' +
                ", OrderType='" + OrderType + '\'' +
                ", Status='" + Status + '\'' +
                ", StatusText='" + StatusText + '\'' +
                ", TotalAmount='" + TotalAmount + '\'' +
                ", TaxAmount='" + TaxAmount + '\'' +
                ", TotalPrice='" + TotalPrice + '\'' +
                ", Currency='" + Currency + '\'' +
                ", TotalWeight='" + TotalWeight + '\'' +
                ", WeightUnit='" + WeightUnit + '\'' +
                ", OrderUnit='" + OrderUnit + '\'' +
                ", Note='" + Note + '\'' +
                ", RejectReason='" + RejectReason + '\'' +
                ", FeUserId='" + FeUserId + '\'' +
                ", CreatedDate='" + CreatedDate + '\'' +
                ", CreatedBy='" + CreatedBy + '\'' +
                ", ChangedDate='" + ChangedDate + '\'' +
                ", ChangedBy='" + ChangedBy + '\'' +
                '}';
            }
        }

    }

}
