package com.ais.saleportal.domain;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "groups")
@Getter
@Setter
@RequiredArgsConstructor
public class Group extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @NotBlank
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull @NotBlank
    @Column(name = "description", nullable = false)
    private String description;


    @ManyToMany(
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY
    )
    @JoinTable(
        name = "user_group",
        joinColumns = @JoinColumn(name = "group_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonIncludeProperties({"id","firstName", "lastName", "email", "phone"})
    @ToString.Exclude
    private Set<User> users = new HashSet<>();

    @ManyToMany(
        fetch = FetchType.LAZY,
        mappedBy = "groups",
        cascade = CascadeType.ALL
    )
    @ToString.Exclude
    private Set<Promotion> promotions = new HashSet<>();


    /***********************************************************/

    // users must be MANAGED
    public void addUsers(List<User> users) {
        this.getUsers().addAll(users);
        for (val user : users) {
            user.getGroups().add(this);
        }
    }


    // users must be MANAGED
    public void removeUsers(List<User> users) {
        users.forEach(this.getUsers()::remove);
        for (val user : users) {
            user.getGroups().remove(this);
        }
    }

    // users must be MANAGED
    public void removeAllUsers() {
        users.forEach(this.getUsers()::remove);
        for (val user : users) {
            user.getGroups().remove(this);
        }
    }

    // promotions must be MANAGED
    public void removeAllPromotions() {
        promotions.forEach(this.getPromotions()::remove);
        for (val promotion : promotions) {
            promotion.getGroups().remove(this);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
           "id = " + id + ", " +
           "name = " + name + ", " +
           "description = " + description + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Group group = (Group) o;
        return id != null && Objects.equals(id, group.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
