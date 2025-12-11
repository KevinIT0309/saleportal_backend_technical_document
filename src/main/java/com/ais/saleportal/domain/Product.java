package com.ais.saleportal.domain;

import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table
@Data
@Builder(toBuilder=true)
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Product extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String materialNumber;

    @Column
    private String salesMatNumber;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private List<ProductImage> images;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Product object = (Product) o;
        return id != null && Objects.equals(id, object.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
