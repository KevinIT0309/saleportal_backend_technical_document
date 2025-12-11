package com.ais.saleportal.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryMaterialReportResponseDTO {

    @JsonProperty("Material")
    private String Matnr;
    @JsonProperty("Material_Description")
    private String Maktx;
    @JsonProperty("Plant")
    private String Werks;
    @JsonProperty("Name1")
    private String Name1;
    @JsonProperty("Storage_Location")
    private String Lgort;
    @JsonProperty("Storage_Location_Description")
    private String Lgobe;
    @JsonProperty("Material_Type")
    private String Mtart;
    @JsonProperty("Material_Group")
    private String Matkl;
    @JsonProperty("Unrestricted")
    private String Labst;
    @JsonProperty("Base_Unit_Measure")
    private String Meins;
    @JsonProperty("Unrestricted_")
    private String Cwm_labst;
    @JsonProperty("Parallel_UoM")
    private String Cwm_meins;
    @JsonProperty("Unrestricted_Bo")
    private String Zlabst;
}
