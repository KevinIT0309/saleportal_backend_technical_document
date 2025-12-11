package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.NewsType;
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
public class News extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;

    @Column
    private Long urlId;

    @Column
    private String url;

    @NotNull
    @Column(nullable = false)
    private Boolean isEnabled;

    @Enumerated(EnumType.STRING)
    @Column
    private ObjectType objectType;

    @Enumerated(EnumType.STRING)
    @Column
    private NewsType type;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        News news = (News) o;
        return id != null && Objects.equals(id, news.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
