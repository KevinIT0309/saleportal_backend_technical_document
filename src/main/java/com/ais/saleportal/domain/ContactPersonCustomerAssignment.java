package com.ais.saleportal.domain;

import javax.persistence.*;
import java.io.Serializable;
/*
This assignment from customer side, it is list of contact person (sale) belong to customer
*/
@Entity
@Table(name = "contact_person_customer_assignment",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"contact_person_number","sap_customer_number"})
        }
)
public class ContactPersonCustomerAssignment extends AbstractAuditingEntity implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "contact_person_number", nullable = false)
        private String contactPersonNumber;// sale person for purpose is contact

        @Column(name = "sap_customer_number", nullable = false)
        private String sapCustomerNumber;


        public ContactPersonCustomerAssignment() {
        }

        public ContactPersonCustomerAssignment(Long id, String contactPersonNumber, String sapCustomerNumber) {
                this.id = id;
                this.contactPersonNumber = contactPersonNumber;
                this.sapCustomerNumber = sapCustomerNumber;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getContactPersonNumber() {
                return contactPersonNumber;
        }

        public void setContactPersonNumber(String contactPersonNumber) {
                this.contactPersonNumber = contactPersonNumber;
        }

        public String getSapCustomerNumber() {
                return sapCustomerNumber;
        }

        public void setSapCustomerNumber(String sapCustomerNumber) {
                this.sapCustomerNumber = sapCustomerNumber;
        }

        @Override
        public String toString() {
                return "ContactPersonCustomerAssignment{" +
                "id=" + id +
                ", contactPersonNumber='" + contactPersonNumber + '\'' +
                ", sapCustomerNumber='" + sapCustomerNumber + '\'' +
                '}';
        }
}
