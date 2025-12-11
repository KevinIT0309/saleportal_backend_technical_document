package com.ais.saleportal.repository;

import com.ais.saleportal.domain.ContactPersonCustomerAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContactPersonCustomerAssignmentRepository extends JpaRepository<ContactPersonCustomerAssignment, Long> {

    @Modifying @Transactional
    @Query(value = "delete from public.contact_person_customer_assignment where sap_customer_number like :sapCustomerNumber", nativeQuery = true)
    void deleteBySapCustomerNumber(String sapCustomerNumber);

    List<ContactPersonCustomerAssignment> findAllByContactPersonNumber(String contactPersonNumber);

    List<ContactPersonCustomerAssignment> findAllBySapCustomerNumber(String sapCustomerNumber);

    Optional<ContactPersonCustomerAssignment> findByContactPersonNumberAndSapCustomerNumber(String contactPersonNumber, String sapCustomerNumber);

}
