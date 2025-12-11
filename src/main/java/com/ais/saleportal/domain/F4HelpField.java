package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.*;
import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "f4_help_fields",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"object_type","field_name"})
    }
)
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class F4HelpField extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "object_type", nullable = false)
    private ObjectType objectType;

    @Column(name = "field_name", nullable = false)
    private String fieldName;

    @Column(name = "field_description", nullable = false)
    private String fieldDescription;

    @OneToMany(
       fetch = FetchType.LAZY,
       mappedBy = "f4HelpField",
       cascade = CascadeType.ALL,
       orphanRemoval = true
    )
    @ToString.Exclude
    private List<F4HelpPossibleEntry> f4HelpPossibleEntries = new ArrayList<>();

}
