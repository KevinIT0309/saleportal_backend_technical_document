package com.ais.saleportal.dto.response;

import com.ais.saleportal.dto.enumeration.SaleOrderStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleOrderResponseDTO {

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

    @JsonProperty("Status")
    private String Status;

    @JsonProperty("StatusText")
    private String StatusText;

    @JsonProperty("Status_Key")
    private SaleOrderStatus statusKey;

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

}
