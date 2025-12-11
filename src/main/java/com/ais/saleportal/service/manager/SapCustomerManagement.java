package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.SapCustomer;
import com.ais.saleportal.dto.request.SapCustomerCreateRequestDTO;
import io.vavr.control.Try;

import java.util.List;

public interface SapCustomerManagement {

    Try<SapCustomer> create(SapCustomerCreateRequestDTO dto);

    List<SapCustomer> list();

}
