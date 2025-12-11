package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.SapCustomer;
import com.ais.saleportal.domain.ShipToParty;
import com.ais.saleportal.domain.enumeration.CustomerType;
import com.ais.saleportal.dto.request.SapCustomerCreateRequestDTO;
import com.ais.saleportal.service.manager.mapper.CentralMapper;
import com.ais.saleportal.repository.SapCustomerRepository;
import com.ais.saleportal.repository.ShipToPartyRepository;
import com.ais.saleportal.service.manager.SapCustomerManagement;
import io.vavr.control.Try;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SapCustomerManagementImpl implements SapCustomerManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private CentralMapper centralMapper;

    @Autowired
    private ShipToPartyRepository shipToPartyRepository;
    @Autowired
    private SapCustomerRepository sapCustomerRepository;

    @Override
    @Transactional
    public Try<SapCustomer> create(SapCustomerCreateRequestDTO dto) {

        Optional<SapCustomer> sapCustomer = sapCustomerRepository.findByCustomer(dto.getCustomer());
        if (sapCustomer.isPresent()){ // TODO: update
            //* clear ship to party first *//
            sapCustomer.get().getShipToParties().clear();

            logger.info("Customer was created already, now system will update it");
            sapCustomer.get().setCustomer(dto.getCustomer());
            sapCustomer.get().setName1(dto.getName1());
            sapCustomer.get().setName2(dto.getName2());

            sapCustomer.get().setPhoneNumber(dto.getPhone_number());
            sapCustomer.get().setTelephoneNumber(dto.getTelephone_number());
            sapCustomer.get().setEmail(dto.getEmail());

            sapCustomer.get().setStreet(dto.getStreet());
            sapCustomer.get().setHouseNumber(dto.getHouse_number());
            sapCustomer.get().setPostalCode(dto.getPostal_code());
            sapCustomer.get().setCity(dto.getCity());
            sapCustomer.get().setCountry(dto.getCountry());
            sapCustomer.get().setCountryDesc(dto.getCountry_desc());
            sapCustomer.get().setCustomerType(CustomerType.END_CUSTOMER);
            sapCustomer.get().setShipToFlag(dto.getShip_to_flag().equals("X"));

            for (SapCustomerCreateRequestDTO.ShipToParty ship_to_party: dto.getShip_to_parties()){
                ShipToParty shipToParty = new ShipToParty(
                    sapCustomer.get() /*refer to id as fk*/,
                    ship_to_party.getCustomer()
                );
                shipToParty.setCreatedBy("SAP_SYSTEM");
                sapCustomer.get().getShipToParties().add(shipToParty);
            }

            SapCustomer sapCustomerSaved = sapCustomerRepository.save(sapCustomer.get());
            return Try.of(() -> sapCustomerSaved)
            .orElse(() -> Try.failure(new Exception("Failure when save Sap Customer")));
        }

        else { // TODO: create new
            SapCustomer sapCustomer_ = new SapCustomer(
                dto.getCustomer(),
                dto.getName1(),
                dto.getName2(),
                dto.getPhone_number(),
                dto.getTelephone_number(),
                dto.getEmail(),
                dto.getStreet(),
                dto.getHouse_number(),
                dto.getPostal_code(),
                dto.getCity(),
                dto.getCountry(),
                dto.getCountry_desc(),
                CustomerType.END_CUSTOMER,
                dto.getShip_to_flag().equals("X"),
                null
            );sapCustomer_.setCreatedBy("SAP_SYSTEM");

            List<ShipToParty> shipToParties = new ArrayList<>();
            for (SapCustomerCreateRequestDTO.ShipToParty ship_to_party: dto.getShip_to_parties()){
                ShipToParty shipToParty = new ShipToParty(
                    sapCustomer_ /*refer to id as fk*/,
                    ship_to_party.getCustomer()
                );
                shipToParty.setCreatedBy("SAP_SYSTEM");
                shipToParties.add(shipToParty);
            }
            sapCustomer_.setShipToParties(shipToParties);

            SapCustomer sapCustomerSaved = sapCustomerRepository.save(sapCustomer_);
            return Try.of(() -> sapCustomerSaved)
            .orElse(() -> Try.failure(new Exception("Failure when save Sap Customer")));

        }


    }

    @Override
    public List<SapCustomer> list() {
        return sapCustomerRepository.findAll();
    }
}
