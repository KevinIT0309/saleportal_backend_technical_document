package com.ais.saleportal.repository;

import com.ais.saleportal.domain.SapCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SapCustomerRepository extends JpaRepository<SapCustomer,Long> {

    Optional<SapCustomer> findByCustomer(String customer);

}
