package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.ObjectType;
import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table
@Data
@Builder(toBuilder=true)
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Catalogue extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;

    @NotNull
    @NotBlank
    @Column(nullable = false)
    private String fsFileName;

    @NotNull
    @NotBlank
    @Column(nullable = false)
    private String fileName;

    @Column
    private String fsThumbnailName;

    @Column
    private String thumbnailName;

    @NotNull
    @Column(nullable = false)
    private Boolean isEnabled;

    @Column
    private String brandName;

    @Enumerated(EnumType.STRING)
    @Column
    private ObjectType objectType;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Catalogue catalogue = (Catalogue) o;
        return id != null && Objects.equals(id, catalogue.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
