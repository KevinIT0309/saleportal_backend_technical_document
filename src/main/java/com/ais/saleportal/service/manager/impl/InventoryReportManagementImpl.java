package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.dto.request.InventoryMaterialReportRequestDTO;
import com.ais.saleportal.dto.response.InventoryMaterialReportResponseDTO;
import com.ais.saleportal.service.manager.InventoryReportManagement;
import com.ais.saleportal.service.sapdto.InventoryMaterialReport;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryReportManagementImpl implements InventoryReportManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final RestTemplate restTemplate;

    private final String URL_INVENTORY_MATERIAL_REPORT;
//    String URL_INVENTORY_MATERIAL_REPORT = "http://alpdev.alualpha.com:8002/sap/opu/odata/sap/ZREAD_MATERIALS_SRV/MaterialsSet?$format=json&$filter=Werks eq '9999' and Matkl eq '1000841' and Mtart eq 'M01' and (Matnr eq '20-DT1010009-600' or Matnr eq '20-DT3212012-600')";

    public InventoryReportManagementImpl(@Value("${sap.url}") String sapUrl, RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.URL_INVENTORY_MATERIAL_REPORT = sapUrl + "sap/opu/odata/sap/ZREAD_MATERIALS_SRV/MaterialsSet?$format=json";
    }

    /*
    * Werk: plant
    * Mtart: material type
    * Matkl: material_group
    * Matnr: materials
    * */
    @Override
    public List<InventoryMaterialReportResponseDTO> inventory_material(InventoryMaterialReportRequestDTO dto) {

        List<InventoryMaterialReportResponseDTO> inventoryMaterialReportResponseDTOList = new ArrayList<>();
        val url = new StringBuilder(URL_INVENTORY_MATERIAL_REPORT);

        val filter = new StringBuilder();
        if (dto.getPlant() != null && !dto.getPlant().equals("")){
            filter.append("Werks eq " + "'").append(dto.getPlant()).append("'");
        }
        if (dto.getMaterial_type() != null && !dto.getMaterial_type().equals("")){
            filter.append(" and Mtart eq " + "'").append(dto.getMaterial_type()).append("'");
        }
        if (dto.getMaterial_group() != null && !dto.getMaterial_group().equals("")){
            filter.append(" and Matkl eq " + "'").append(dto.getMaterial_group()).append("'");
        }
        if (dto.getMaterials() != null && dto.getMaterials().size() > 0){
            filter.append(" and(");
            int count = 0;
            for (String m : dto.getMaterials()){
                count ++;
                if (count == 1){
                    filter.append("Matnr eq " + "'").append(m).append("'");
                } else {
                    filter.append(" or ").append("Matnr eq " + "'").append(m).append("'");
                }

            }
            filter.append(")");
        }
        val resFilter = filter.toString();

        String resUrl;
        if (resFilter.isEmpty()) {
            resUrl = url.toString();
        } else {
            logger.info(">> has filter -->> " + resFilter);
            resUrl = url.append("&$filter=").append(filter).toString();
        }

        logger.info("Final url : {}", resUrl);
        ResponseEntity<InventoryMaterialReport> result = restTemplate.exchange(resUrl, HttpMethod.GET,new HttpEntity<>(getHeaders()),InventoryMaterialReport.class);
        logger.info(">> Status code = {}", result.getStatusCodeValue());
        if (result.getStatusCodeValue() == 200) {
            logger.info("Size of result: {}", result.getBody().getData().getResults().size());
            for (InventoryMaterialReport.Data.Entry entry: result.getBody().getData().getResults()){
                inventoryMaterialReportResponseDTOList.add(
                    new InventoryMaterialReportResponseDTO(
                        entry.getMatnr(),
                        entry.getMaktx(),
                        entry.getWerks(),
                        entry.getName1(),
                        entry.getLgort(),
                        entry.getLgobe(),
                        entry.getMtart(),
                        entry.getMatkl(),
                        entry.getLabst(),
                        entry.getMeins(),
                        entry.getCwm_labst(),
                        entry.getCwm_meins(),
                        entry.getZlabst()
                    )
                );
            }
        }
        return inventoryMaterialReportResponseDTOList;
    }


    private static HttpHeaders getHeaders(){
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("ALPPORTAL","AIS$202408VN");
        headers.add("Content-Type", "application/json");
        return headers;
    }
}
