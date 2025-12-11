package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.Language;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.vavr.control.Option;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.*;

/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@RequiredArgsConstructor
public class User extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String fullName;

//    @NotNull @NotBlank @Size(min = 1, max = 50)
    @Column(name = "first_name")
    private String firstName;

//    @NotNull @NotBlank @Size(min = 1, max = 50)// this change due to requirement
    @Column(name = "last_name")
    private String lastName;

    @Column(name = "user_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus userStatus;

    @Column(name = "user_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserType userType;

    @NotNull @NotBlank @Size(min = 3, max = 50)
    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @NotNull @NotBlank @JsonIgnore
    @Column(name = "password", nullable = false)
    private String password;

//    @Email @NotNull @NotBlank @Size(min = 10, max = 40)
//    @Column(name = "email", unique = true, nullable = false)
    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;

    @Column(name = "sap_customer_id")
    private String sapCustomerId;

    @Column(name = "address")
    private String address;

    @JsonIgnore
    @Column(name = "sale_org")
    private String saleOrg;

    @JsonIgnore
    @Column(name = "distribution")
    private String distribution;

    @JsonIgnore
    @Column(name = "division")
    private String division;

    @Column(name = "default_page", nullable = false)
    @Enumerated(EnumType.STRING)
    private Page page;

    @Column(name = "default_language", nullable = false)
    @Enumerated(EnumType.STRING)
    private Language language;

    @Column(name = "fs_avatar_name")
    private String fsAvatarName;

    @ManyToMany(
        fetch = FetchType.EAGER,
        cascade = CascadeType.ALL
    )
    @JoinTable(name = "user_role",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @OneToMany(
        fetch = FetchType.EAGER,
        mappedBy = "user",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<Notification> notifications = new ArrayList<>();


//    @ManyToMany(
//        fetch = FetchType.EAGER,
//        mappedBy = "customers",
//        cascade = CascadeType.ALL
//    )
//    private Set<Promotion> promotions = new HashSet<>();


    @ManyToMany(mappedBy = "users", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"users", "promotions"})
    @Fetch(FetchMode.JOIN)
    private Set<Group> groups = new HashSet<>();




    /***********************************************************/


//    public Set<Promotion> getPromotions() {
//        return promotions;
//    }
//    public void setPromotions(Set<Promotion> promotions) {
//        this.promotions = promotions;
//    }

    public Option<String> getFsAvatarNameOpt() {
        return Option.of(fsAvatarName);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        User user = (User) o;
        return id != null && Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
           "id = " + id + ", " +
           "firstName = " + firstName + ", " +
           "lastName = " + lastName + ", " +
           "userStatus = " + userStatus + ", " +
           "userType = " + userType + ", " +
           "username = " + username + ", " +
           "password = " + password + ", " +
           "email = " + email + ", " +
           "phone = " + phone + ", " +
           "sapCustomerId = " + sapCustomerId + ", " +
           "address = " + address + ", " +
           "saleOrg = " + saleOrg + ", " +
           "distribution = " + distribution + ", " +
           "division = " + division + ", " +
           "page = " + page + ", " +
           "language = " + language + ", " +
           "fsAvatarName = " + fsAvatarName + ")";
    }
}
