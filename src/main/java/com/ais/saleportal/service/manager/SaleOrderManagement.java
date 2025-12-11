package com.ais.saleportal.service.manager;

import com.ais.saleportal.dto.request.ProductionOrderRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderCreateRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderUpdateRequestDTO;
import com.fasterxml.jackson.databind.JsonNode;
import io.vavr.control.Try;

import java.util.List;
import java.util.Map;

public interface SaleOrderManagement {

//    Try<Object> list();

    Try<Object> customer_so(String sap_api_url, String sap_customer_id);
    Try<Object> customer_so_detail(String sap_api_url, String sap_customer_id);
    Try<Object> so_delete(String po_number);


    Try<Object> so_create(JsonNode dto, String sap_api_url);
    Try<Object> so_update(SaleOrderUpdateRequestDTO dto);
    Try<Object> production_order(List<ProductionOrderRequestDTO> dto);

}
