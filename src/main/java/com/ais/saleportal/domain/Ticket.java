package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.ObjectType;
import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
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
public class Ticket extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @NotNull
    @Column(nullable = false)
    private Boolean isEnabled;

    @Enumerated(EnumType.STRING)
    @Column
    private ObjectType objectType;

    @Column
    private String phone;

    @Column
    private String location;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Ticket ticket = (Ticket) o;
        return id != null && Objects.equals(id, ticket.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
