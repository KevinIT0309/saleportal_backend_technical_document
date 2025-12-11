package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class SaleOrderDetail {

    @JsonProperty("d")
    private Data d;

    public SaleOrderDetail(){}

    public SaleOrderDetail(Data d){this.d = d;}

    public Data getD() {
        return d;
    }

    public void setD(Data d) {
        this.d = d;
    }

    @Override
    public String toString() {
        return "SaleOrderDetail{" +
            "d=" + d +
            '}';
    }

    public static class Data {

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

        @JsonProperty("Items")
        private Item Items;

        public Data() {
        }

        public Data(MetaData __metadata, String orderNumber, String SAPOrderNumber, String role, String customer, String customerName, String orderDate, String deliveryDate, String shipToParty, String shipToName, String shipToAddress, String salesOrg, String distributionChannel, String division, String orderType, String status, String statusText, String totalAmount, String taxAmount, String totalPrice, String currency, String totalWeight, String weightUnit, String orderUnit, String note, String rejectReason, String feUserId, String createdDate, String createdBy, String changedDate, String changedBy, Item items) {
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
            Items = items;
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

        public Item getItems() {
            return Items;
        }

        public void setItems(Item items) {
            Items = items;
        }

        @Override
        public String toString() {
            return "Data{" +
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
                ", Items=" + Items +
                '}';
        }

        // *** Item ***
        public static class Item {

            @JsonProperty("results")
            private List<Entry> results = new ArrayList<>();

            public Item(){
            }
            public Item(List<Entry> results){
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

                @JsonProperty("OrderItem")
                private String OrderItem;

                @JsonProperty("Material")
                private String Material;

                @JsonProperty("MaterialText")
                private String MaterialText;

                @JsonProperty("OrderQuantity")
                private String OrderQuantity;

                @JsonProperty("OrderUnit")
                private String OrderUnit;

                @JsonProperty("NetWeight")
                private String NetWeight;

                @JsonProperty("TotalWeight")
                private String TotalWeight;

                @JsonProperty("WeightUnit")
                private String WeightUnit;

                @JsonProperty("NetPrice")
                private String NetPrice;

                @JsonProperty("TotalPrice")
                private String TotalPrice;

                @JsonProperty("StockQty")
                private String StockQty;

                @JsonProperty("Currency")
                private String Currency;

                @JsonProperty("MinimumOrderQty")
                private String MinimumOrderQty;

                @JsonProperty("StatusCode")
                private String StatusCode;

                @JsonProperty("StatusDesc")
                private String StatusDesc;

                @JsonProperty("TotalDeliveryQty")
                private String TotalDeliveryQty;

                @JsonProperty("LastDeliveryDate")
                private String LastDeliveryDate;

                @JsonProperty("PriorityFlag")
                private String PriorityFlag;

                @JsonProperty("TotalAmount")
                private String TotalAmount;

                @JsonProperty("TaxAmount")
                private String TaxAmount;

                @JsonProperty("PricingDate")
                private String PricingDate;

                @JsonProperty("ProductStatus")
                private String ProductStatus;


                public Entry() {
                }

                public Entry(MetaData __metadata, String orderNumber, String orderItem, String material, String materialText, String orderQuantity, String orderUnit, String netWeight, String totalWeight, String weightUnit, String netPrice, String totalPrice, String stockQty, String currency, String minimumOrderQty, String statusCode, String statusDesc, String totalDeliveryQty, String lastDeliveryDate, String priorityFlag, String totalAmount, String taxAmount, String pricingDate, String productStatus) {
                    this.__metadata = __metadata;
                    OrderNumber = orderNumber;
                    OrderItem = orderItem;
                    Material = material;
                    MaterialText = materialText;
                    OrderQuantity = orderQuantity;
                    OrderUnit = orderUnit;
                    NetWeight = netWeight;
                    TotalWeight = totalWeight;
                    WeightUnit = weightUnit;
                    NetPrice = netPrice;
                    TotalPrice = totalPrice;
                    StockQty = stockQty;
                    Currency = currency;
                    MinimumOrderQty = minimumOrderQty;
                    StatusCode = statusCode;
                    StatusDesc = statusDesc;
                    TotalDeliveryQty = totalDeliveryQty;
                    LastDeliveryDate = lastDeliveryDate;
                    PriorityFlag = priorityFlag;
                    TotalAmount = totalAmount;
                    TaxAmount = taxAmount;
                    PricingDate = pricingDate;
                    ProductStatus = productStatus;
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

                public String getOrderItem() {
                    return OrderItem;
                }

                public void setOrderItem(String orderItem) {
                    OrderItem = orderItem;
                }

                public String getMaterial() {
                    return Material;
                }

                public void setMaterial(String material) {
                    Material = material;
                }

                public String getMaterialText() {
                    return MaterialText;
                }

                public void setMaterialText(String materialText) {
                    MaterialText = materialText;
                }

                public String getOrderQuantity() {
                    return OrderQuantity;
                }

                public void setOrderQuantity(String orderQuantity) {
                    OrderQuantity = orderQuantity;
                }

                public String getOrderUnit() {
                    return OrderUnit;
                }

                public void setOrderUnit(String orderUnit) {
                    OrderUnit = orderUnit;
                }

                public String getNetWeight() {
                    return NetWeight;
                }

                public void setNetWeight(String netWeight) {
                    NetWeight = netWeight;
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

                public String getNetPrice() {
                    return NetPrice;
                }

                public void setNetPrice(String netPrice) {
                    NetPrice = netPrice;
                }

                public String getTotalPrice() {
                    return TotalPrice;
                }

                public void setTotalPrice(String totalPrice) {
                    TotalPrice = totalPrice;
                }

                public String getStockQty() {
                    return StockQty;
                }

                public void setStockQty(String stockQty) {
                    StockQty = stockQty;
                }

                public String getCurrency() {
                    return Currency;
                }

                public void setCurrency(String currency) {
                    Currency = currency;
                }

                public String getMinimumOrderQty() {
                    return MinimumOrderQty;
                }

                public void setMinimumOrderQty(String minimumOrderQty) {
                    MinimumOrderQty = minimumOrderQty;
                }

                public String getStatusCode() {
                    return StatusCode;
                }

                public void setStatusCode(String statusCode) {
                    StatusCode = statusCode;
                }

                public String getStatusDesc() {
                    return StatusDesc;
                }

                public void setStatusDesc(String statusDesc) {
                    StatusDesc = statusDesc;
                }

                public String getTotalDeliveryQty() {
                    return TotalDeliveryQty;
                }

                public void setTotalDeliveryQty(String totalDeliveryQty) {
                    TotalDeliveryQty = totalDeliveryQty;
                }

                public String getLastDeliveryDate() {
                    return LastDeliveryDate;
                }

                public void setLastDeliveryDate(String lastDeliveryDate) {
                    LastDeliveryDate = lastDeliveryDate;
                }

                public String getPriorityFlag() {
                    return PriorityFlag;
                }

                public void setPriorityFlag(String priorityFlag) {
                    PriorityFlag = priorityFlag;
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

                public String getPricingDate() {
                    return PricingDate;
                }

                public void setPricingDate(String pricingDate) {
                    PricingDate = pricingDate;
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
                    ", OrderNumber='" + OrderNumber + '\'' +
                    ", OrderItem='" + OrderItem + '\'' +
                    ", Material='" + Material + '\'' +
                    ", MaterialText='" + MaterialText + '\'' +
                    ", OrderQuantity='" + OrderQuantity + '\'' +
                    ", OrderUnit='" + OrderUnit + '\'' +
                    ", NetWeight='" + NetWeight + '\'' +
                    ", TotalWeight='" + TotalWeight + '\'' +
                    ", WeightUnit='" + WeightUnit + '\'' +
                    ", NetPrice='" + NetPrice + '\'' +
                    ", TotalPrice='" + TotalPrice + '\'' +
                    ", StockQty='" + StockQty + '\'' +
                    ", Currency='" + Currency + '\'' +
                    ", MinimumOrderQty='" + MinimumOrderQty + '\'' +
                    ", StatusCode='" + StatusCode + '\'' +
                    ", StatusDesc='" + StatusDesc + '\'' +
                    ", TotalDeliveryQty='" + TotalDeliveryQty + '\'' +
                    ", LastDeliveryDate='" + LastDeliveryDate + '\'' +
                    ", PriorityFlag='" + PriorityFlag + '\'' +
                    ", TotalAmount='" + TotalAmount + '\'' +
                    ", TaxAmount='" + TaxAmount + '\'' +
                    ", PricingDate='" + PricingDate + '\'' +
                    ", ProductStatus='" + ProductStatus + '\'' +
                    '}';
                }
            }
        }
        // *** Item ***

    }
}
