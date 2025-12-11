package com.ais.saleportal.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "f4_help_possible_entries",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"entry_value","f4_help_field_id"})
    }
)
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class F4HelpPossibleEntry extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entry_value", nullable = false)
    private String entryValue;

    @Column(name = "entry_description", nullable = false)
    private String entryDescription;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "f4_help_field_id")
    @ToString.Exclude
    private F4HelpField f4HelpField;


}
