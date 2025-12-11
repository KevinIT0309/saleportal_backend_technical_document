package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.dto.request.ProductionOrderRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderCreateRequestDTO;
import com.ais.saleportal.dto.request.SaleOrderUpdateRequestDTO;
import com.ais.saleportal.service.endservice.SaleOrderService;
import com.ais.saleportal.service.manager.SaleOrderManagement;
import com.fasterxml.jackson.databind.JsonNode;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SaleOrderServiceImpl implements SaleOrderService {

    @Autowired
    private SaleOrderManagement saleOrderManagement;

//    @Override
//    public Try<Object> list() {
//        return saleOrderManagement.list();
//    }

    @Override
    public Try<Object> customer_so(String sap_api_url, String sap_customer_id) {
        return saleOrderManagement.customer_so(sap_api_url, sap_customer_id);
    }

    @Override
    public Try<Object> customer_so_detail(String sap_api_url, String sap_customer_id) {
        return saleOrderManagement.customer_so_detail(sap_api_url, sap_customer_id);
    }

    @Override
    public Try<Object> so_delete(String po_number) {
        return saleOrderManagement.so_delete(po_number);
    }




    @Override
    public Try<Object> so_create(JsonNode dto, String sap_api_url) {
        return saleOrderManagement.so_create(dto, sap_api_url);
    }

    @Override
    public Try<Object> so_update(SaleOrderUpdateRequestDTO dto) {
        return saleOrderManagement.so_update(dto);
    }

    @Override
    public Try<Object> production_order(List<ProductionOrderRequestDTO> dto) {
        return saleOrderManagement.production_order(dto);
    }
}
