package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.ResourceType;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "resources",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"object_type","object_id"})
    }
)
public class Resource extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cred", nullable = false, unique = true)
    private String cred;

    @Column(name = "object_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private ResourceType resourceType;

    @Column(name = "object_id", nullable = false)
    private Long objectId;

    @Column(name = "direct_url", nullable = false)
    private String directUrl;

    public Resource() {
    }

    public Resource(String cred, ResourceType resourceType, Long objectId, String directUrl) {
        this.cred = cred;
        this.resourceType = resourceType;
        this.objectId = objectId;
        this.directUrl = directUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCred() {
        return cred;
    }

    public void setCred(String cred) {
        this.cred = cred;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public Long getObjectId() {
        return objectId;
    }

    public void setObjectId(Long objectId) {
        this.objectId = objectId;
    }

    public String getDirectUrl() {
        return directUrl;
    }

    public void setDirectUrl(String directUrl) {
        this.directUrl = directUrl;
    }

    @Override
    public String toString() {
        return "Resource{" +
            "id=" + id +
            ", cred='" + cred + '\'' +
            ", resourceType=" + resourceType +
            ", objectId=" + objectId +
            ", directUrl='" + directUrl + '\'' +
            '}';
    }
}
