package com.ais.saleportal.domain;

import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table
@Data
@Builder(toBuilder=true)
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ProductImage extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String urlId;

    @Column
    private String url;

    @Column
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "product_id")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Product product;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        ProductImage object = (ProductImage) o;
        return id != null && Objects.equals(id, object.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
