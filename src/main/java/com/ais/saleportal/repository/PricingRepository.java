package com.ais.saleportal.repository;

import com.ais.saleportal.domain.Pricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PricingRepository extends JpaRepository<Pricing,Long> {
}
