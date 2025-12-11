package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.SapCustomer;
import com.ais.saleportal.dto.request.SapCustomerCreateRequestDTO;
import com.ais.saleportal.service.endservice.SapCustomerService;
import com.ais.saleportal.service.manager.SapCustomerManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SapCustomerServiceImpl implements SapCustomerService {

    @Autowired
    private SapCustomerManagement sapCustomerManagement;

    @Override
    public Try<SapCustomer> create(SapCustomerCreateRequestDTO dto) {
        return sapCustomerManagement.create(dto);
    }

    @Override
    public List<SapCustomer> list() {
        return sapCustomerManagement.list();
    }
}
