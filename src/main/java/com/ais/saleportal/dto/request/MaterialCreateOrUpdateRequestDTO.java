package com.ais.saleportal.dto.request;

import com.ais.saleportal.domain.Material;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaterialCreateOrUpdateRequestDTO {

    private String material_number;

    private String name;

    private String description;

    private String unit_measure;

    private String net_weight;

    private String weight_unit;

    private String gross_weight;

//    private List<MaterialEntry> material_list;
//
//    @Data
//    @AllArgsConstructor
//    @NoArgsConstructor
//    public static class MaterialEntry {
//        private String material_number;
//
//        private String name;
//
//        private String description;
//
//        private String unit_measure;
//
//        private String net_weight;
//
//        private String weight_unit;
//
//        private String gross_weight;
//    }
}
