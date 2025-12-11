package com.ais.saleportal.repository;

import com.ais.saleportal.domain.SaleCustomerAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
public interface SaleCustomerAssignmentRepository extends JpaRepository<SaleCustomerAssignment, Long> {

    @Modifying @Transactional
    @Query(value = "delete from public.sale_customer_assignment where sap_customer_number like :sapCustomerNumber", nativeQuery = true)
    void deleteBySapCustomerNumber(String sapCustomerNumber);

    List<SaleCustomerAssignment> findAllByInternalUserNumber(String internalUserNumber);

    List<SaleCustomerAssignment> findAllBySapCustomerNumber(String sapCustomerNumber);

    Optional<SaleCustomerAssignment> findByInternalUserNumberAndSapCustomerNumber(String internalUserNumber, String sapCustomerNumber);

}
