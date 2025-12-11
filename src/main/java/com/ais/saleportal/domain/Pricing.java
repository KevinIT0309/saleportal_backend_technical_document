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
@Table(name = "pricings")
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class Pricing extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column
    private String brandName;

    @Enumerated(EnumType.STRING)
    @Column
    private ObjectType objectType;

    @NotNull
    @NotBlank
    @Column(name = "fs_file_name", nullable = false)
    private String fsFileName;

    @NotNull
    @NotBlank
    @Column(name = "file_name", nullable = false)
    private String fileName;


    @NotNull
    @Column(name = "is_enabled", nullable = false)
    private Boolean isEnabled;

//    @NotNull
//    @NotBlank
//    @Size(min = 5, max = 50)
//    @Column(name = "short_message", nullable = false)
//    private String shortMessage;
//
//    @NotNull @NotBlank @Size(min = 10, max = 100)
//    @Column(name = "description", nullable = false)
//    private String description;
//
//    @Column(name = "read_time")
//    private Instant readTime;
//
//    @JsonIgnore
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "user_id")
//    private User user;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Pricing pricing = (Pricing) o;
        return id != null && Objects.equals(id, pricing.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
