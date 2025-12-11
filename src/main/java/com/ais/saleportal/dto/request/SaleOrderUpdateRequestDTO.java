package com.ais.saleportal.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleOrderUpdateRequestDTO {

    private Boolean submit;//place order: true - keep current state: false
    private SaleOrderUpdateBody saleOrderUpdateBody;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SaleOrderUpdateBody {
        @JsonProperty("OrderNumber")
        @NotNull @NotBlank
        private String OrderNumber;

        @JsonProperty("SAPOrderNumber")
        private String SAPOrderNumber;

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

        @JsonProperty("Status")
        private String Status;

        @JsonProperty("StatusText")
        private String StatusText;

        @JsonProperty("TotalPrice")
        private String TotalPrice;

        @JsonProperty("Currency")
        private String Currency;

        @JsonProperty("TotalWeight")
        private String TotalWeight;

        @JsonProperty("WeightUnit")
        private String WeightUnit;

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

        @NotNull @NotBlank
        @JsonProperty("ChangedDate")
        private String ChangedDate;

        @NotNull @NotBlank
        @JsonProperty("ChangedBy")
        private String ChangedBy;

        @JsonProperty("Items")
        private List<Item> Items = new ArrayList<>();

        @Data
        @AllArgsConstructor
        @NoArgsConstructor
        public static class Item {

            @NotNull @NotBlank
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

            @JsonProperty("Currency")
            private String Currency;

            @JsonProperty("PriorityFlag")
            private String PriorityFlag;

        }
    }



}
