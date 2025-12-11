package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "notifications")
public class Notification extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "object_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private ObjectType objectType;

    @Column(name = "object_id")
    private String objectID;

    @NotNull @NotBlank @Size(min = 5, max = 50)
    @Column(name = "short_message", nullable = false)
    private String shortMessage;

    @NotNull @NotBlank @Size(min = 10, max = 100)
    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "read_time")
    private Instant readTime;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    /***********************************************************/
    public Notification() {
    }

    public Notification(ObjectType objectType, String objectID, String shortMessage, String description, Instant readTime, User user) {
        this.objectType = objectType;
        this.objectID = objectID;
        this.shortMessage = shortMessage;
        this.description = description;
        this.readTime = readTime;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ObjectType getObjectType() {
        return objectType;
    }

    public void setObjectType(ObjectType objectType) {
        this.objectType = objectType;
    }

    public String getObjectID() {
        return objectID;
    }

    public void setObjectID(String objectID) {
        this.objectID = objectID;
    }

    public String getShortMessage() {
        return shortMessage;
    }

    public void setShortMessage(String shortMessage) {
        this.shortMessage = shortMessage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getReadTime() {
        return readTime;
    }

    public void setReadTime(Instant readTime) {
        this.readTime = readTime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", objectType=" + objectType +
                ", objectID='" + objectID + '\'' +
                ", shortMessage='" + shortMessage + '\'' +
                ", description='" + description + '\'' +
//                ", readTime=" + readTime +
                ", user=" + user +
                '}';
    }
}
