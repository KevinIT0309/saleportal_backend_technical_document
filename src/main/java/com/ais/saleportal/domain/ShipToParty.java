package com.ais.saleportal.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "ship_to_parties")
public class ShipToParty extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "sapCustomer_id", nullable = false)
    private SapCustomer sapCustomer;

    @NotNull @NotBlank
    @Column(name = "customer", nullable = false)
    private String customer;

    public ShipToParty() {
    }

    public ShipToParty(SapCustomer sapCustomer, String customer) {
        this.sapCustomer = sapCustomer;
        this.customer = customer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SapCustomer getSapCustomer() {
        return sapCustomer;
    }

    public void setSapCustomer(SapCustomer sapCustomer) {
        this.sapCustomer = sapCustomer;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "ShipToParty{" +
        "id=" + id +
        ", sapCustomer=" + sapCustomer +
        ", customer='" + customer + '\'' +
        '}';
    }
}
