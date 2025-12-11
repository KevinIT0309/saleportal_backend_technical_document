package com.ais.saleportal.domain;


import com.ais.saleportal.domain.enumeration.CustomerType;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "sap_customers")
public class SapCustomer extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @NotBlank
    @Column(name = "customer", unique = true, nullable = false)
    private String customer;

    @Column(name = "name1", nullable = false)
    private String name1;

    @Column(name = "name2", nullable = false)
    private String name2;

    @Column(name = "phone_number", nullable = true)
    private String phoneNumber;

    @Column(name = "telephone_number", nullable = true)
    private String telephoneNumber;

    @Column(name = "email", nullable = true)
    private String email;

    @Column(name = "street", nullable = false)
    private String street;

    @Column(name = "house_number", nullable = false)
    private String houseNumber;

    @Column(name = "postal_code", nullable = false)
    private String postalCode;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "country", nullable = false)
    private String country;

    @Column(name = "country_desc")
    private String countryDesc;

    @Column(name = "customer_type")
    @Enumerated(EnumType.STRING)
    private CustomerType customerType;

    @Column(name = "ship_to_flag")
    private Boolean shipToFlag;


    @OneToMany(
        fetch = FetchType.EAGER,
        mappedBy = "sapCustomer",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ShipToParty> shipToParties = new ArrayList<>();
    public SapCustomer() {
    }

    public SapCustomer(String customer, String name1, String name2, String phoneNumber, String telephoneNumber, String email, String street, String houseNumber, String postalCode, String city, String country, String countryDesc, CustomerType customerType, Boolean shipToFlag, List<ShipToParty> shipToParties) {
        this.customer = customer;
        this.name1 = name1;
        this.name2 = name2;
        this.phoneNumber = phoneNumber;
        this.telephoneNumber = telephoneNumber;
        this.email = email;
        this.street = street;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
        this.countryDesc = countryDesc;
        this.customerType = customerType;
        this.shipToFlag = shipToFlag;
        this.shipToParties = shipToParties;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public String getName2() {
        return name2;
    }

    public void setName2(String name2) {
        this.name2 = name2;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountryDesc() {
        return countryDesc;
    }

    public void setCountryDesc(String countryDesc) {
        this.countryDesc = countryDesc;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public Boolean getShipToFlag() {
        return shipToFlag;
    }

    public void setShipToFlag(Boolean shipToFlag) {
        this.shipToFlag = shipToFlag;
    }

    public List<ShipToParty> getShipToParties() {
        return shipToParties;
    }

    public void setShipToParties(List<ShipToParty> shipToParties) {
        this.shipToParties = shipToParties;
    }

    @Override
    public String toString() {
        return "SapCustomer{" +
        "id=" + id +
        ", customer='" + customer + '\'' +
        ", name1='" + name1 + '\'' +
        ", name2='" + name2 + '\'' +
        ", telephoneNumber='" + telephoneNumber + '\'' +
        ", email='" + email + '\'' +
        ", street='" + street + '\'' +
        ", houseNumber='" + houseNumber + '\'' +
        ", postalCode='" + postalCode + '\'' +
        ", city='" + city + '\'' +
        ", country='" + country + '\'' +
        ", countryDesc='" + countryDesc + '\'' +
        ", customerType=" + customerType +
        ", shipToFlag=" + shipToFlag +
        ", shipToParties=" + shipToParties +
        '}';
    }
}
