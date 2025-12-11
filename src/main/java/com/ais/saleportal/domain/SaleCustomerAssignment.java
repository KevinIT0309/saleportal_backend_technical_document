package com.ais.saleportal.domain;

import javax.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "sale_customer_assignment",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"internal_user_number","sap_customer_number"})
    }
)
public class SaleCustomerAssignment extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "internal_user_number", nullable = false)
    private String internalUserNumber;

    @Column(name = "sap_customer_number", nullable = false)
    private String sapCustomerNumber;

    /***********************************************************/
    public SaleCustomerAssignment() {
    }

    public SaleCustomerAssignment(String internalUserNumber, String sapCustomerNumber) {
        this.internalUserNumber = internalUserNumber;
        this.sapCustomerNumber = sapCustomerNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInternalUserNumber() {
        return internalUserNumber;
    }

    public void setInternalUserNumber(String internalUserNumber) {
        this.internalUserNumber = internalUserNumber;
    }

    public String getSapCustomerNumber() {
        return sapCustomerNumber;
    }

    public void setSapCustomerNumber(String sapCustomerNumber) {
        this.sapCustomerNumber = sapCustomerNumber;
    }

    @Override
    public String toString() {
        return "SaleCustomerAssignment{" +
            "id=" + id +
            ", internalUserNumber='" + internalUserNumber + '\'' +
            ", sapCustomerNumber='" + sapCustomerNumber + '\'' +
            '}';
    }
}
