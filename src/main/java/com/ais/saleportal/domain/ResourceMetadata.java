package com.ais.saleportal.domain;

import com.ais.saleportal.domain.enumeration.ResourceType;
import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "resource_metadata")
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class ResourceMetadata extends AbstractAuditingEntity implements Serializable {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @NotNull
   @Column(name = "resource_type", nullable = false)
   @Enumerated(EnumType.STRING)
   private ResourceType resourceType;

   @NotNull
   @NotBlank
   @Column(name = "fs_file_name", nullable = false)
   private String fsFileName;

   @NotNull
   @NotBlank
   @Column(name = "contentType", nullable = false)
   private String contentType;

   @Column
   private Boolean isEnabled;

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
      ResourceMetadata that = (ResourceMetadata) o;
      return id != null && Objects.equals(id, that.id);
   }

   @Override
   public int hashCode() {
      return getClass().hashCode();
   }
}
