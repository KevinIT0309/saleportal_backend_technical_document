package com.ais.saleportal.domain;

import io.vavr.control.Option;
import lombok.*;
import org.hibernate.Hibernate;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "promotions")
@Getter
@Setter
@RequiredArgsConstructor
public class Promotion extends AbstractAuditingEntity implements Serializable {


   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(name = "title")
   private String title;

   @NotNull
   @NotBlank
   @Column(name = "fs_file_name", nullable = false)
   private String fsFileName;


   @NotNull
   @NotBlank
   @Column(name = "file_name", nullable = false)
   private String fileName;


   @NotNull
   @NotBlank
   @Column(name = "fs_thumbnail_name", nullable = false)
   private String fsThumbnailName;

   @NotNull
   @NotBlank
   @Column(name = "thumbnail_name", nullable = false)
   private String thumbnailName;

   @NotNull
   @Column(name = "is_enabled", nullable = false)
   private Boolean isEnabled;

   @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
   @JoinTable(name = "group_promotions",
      joinColumns = @JoinColumn(name = "promotion_id"),
      inverseJoinColumns = @JoinColumn(name = "group_id")
   )
   @ToString.Exclude
   private Set<Group> groups;


   public void addGroups(List<Group> groups) {
      this.getGroups().addAll(groups);
      for (val group : groups) {
         group.getPromotions().add(this);
      }
   }


   public void removeGroups(List<Group> groups) {
      groups.forEach(this.getGroups()::remove);
      for (val group : groups) {
         group.getPromotions().remove(this);
      }
   }


   public void removeAllGroups() {
      for (val group: groups){
         group.getPromotions().remove(this);
      }
      this.groups.clear();
//      groups.forEach(this.getGroups()::remove);
//      for (val group : groups) {
//         group.getPromotions().remove(this);
//      }
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
      Promotion promotion = (Promotion) o;
      return id != null && Objects.equals(id, promotion.id);
   }

   @Override
   public int hashCode() {
      return getClass().hashCode();
   }

   @Override
   public String toString() {
      return getClass().getSimpleName() + "(" +
         "id = " + id + ", " +
         "title = " + title + ", " +
         "fsFileName = " + fsFileName + ", " +
         "fileName = " + fileName + ", " +
         "fsThumbnailName = " + fsThumbnailName + ", " +
         "thumbnailName = " + thumbnailName + ", " +
         "isEnabled = " + isEnabled + ")";
   }
}
