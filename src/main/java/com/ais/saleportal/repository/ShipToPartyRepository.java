package com.ais.saleportal.repository;

import com.ais.saleportal.domain.ShipToParty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipToPartyRepository extends JpaRepository<ShipToParty,Long> {

    void deleteBySapCustomerId(Long sapCustomerId);

    List<ShipToParty> findAllBySapCustomerId(Long sapCustomerId);

//    List<ShipToParty> findAllByCustomerAndSaleOrgAndDistributionAndDivision(String customer, String saleOrg, String distribution, String division);

//    List<ShipToParty> findAllBySapCustomerIdAndSaleOrgAndDistributionAndDivision(Long sapCustomerId, String saleOrg, String distribution, String division);

}
