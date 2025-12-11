package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.Group;
import com.ais.saleportal.domain.Promotion;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.GroupManagement;
import com.ais.saleportal.service.manager.PromotionManagement;
import com.ais.saleportal.service.manager.PromotionManagement.AssignGroupsToPromotionBO;
import com.ais.saleportal.service.manager.PromotionManagement.ListPromotionPagingBO;
import com.ais.saleportal.web.rest.v1.PromotionResourceAPI.AssignmentGroupPromotionRequestDTO;
import io.vavr.Value;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.val;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PromotionWebService {


   private final PromotionManagement promotionManagement;

   private final PromotionDTOMapper promotionDTOMapper;

   public PromotionWebService(PromotionManagement promotionManagement, PromotionDTOMapper promotionDTOMapper) {
      this.promotionManagement = promotionManagement;
      this.promotionDTOMapper = promotionDTOMapper;
   }

   @Transactional
   public Try<PromotionDTO> insertPromotion(MultipartFile content, MultipartFile thumbnail, String title) {
      return promotionManagement.insertPromotion(content, thumbnail, title)
         .map(promotionDTOMapper::toPromotionDTO);
   }

   @Transactional
   public Try<ListPromotionPagingDTO> listPromotionPaging(int page, int size) {
      return Try.of(() -> {
         val pagingDTO = promotionManagement.listPromotionPaging(page, size)
            .get();
         return promotionDTOMapper.toListPromotionPagingDTO(pagingDTO);
      });
   }

   @Transactional
   public Option<PromotionDTO> detailsPromotion(Long id) {
      return promotionManagement.detailsPromotion(id)
         .map(promotionDTOMapper::toPromotionDTO);
   }

   @Transactional
   public Try<AssignGroupsToPromotionDTO> assignUsersToPromotion(AssignmentGroupPromotionRequestDTO dto) {
      return promotionManagement.assignGroupsToPromotion(dto)
         .map(promotionDTOMapper::toAssignUsersToPromotionDTO);
   }

//   @Transactional
//   public Try<UnassignUsersFromPromotionDTO> unassignUsersFromPromotion(List<Long> userIds, Long promotionId) {
//      return promotionManagement.unassignUsersFromPromotion(userIds.toSet(), promotionId)
//         .map(promotionDTOMapper::toUnassignUsersFromPromotionDTO);
//   }

   @Transactional
   public Try<ListPromotionPagingDTO> listPromotionForCustomerPaging(Long customerId, int page, int size) {
      return Try.of(() -> {
         val pagingDTO = promotionManagement
            .listPromotionForCustomerPaging(customerId, page, size)
            .get();
         return promotionDTOMapper.toListPromotionPagingDTO(pagingDTO);
      });
   }

   public Try<Boolean> setEnabledPricing(Long id, Boolean isEnabled) {
      return promotionManagement.setEnabledPromotion(id, isEnabled);
   }

   public Try<Boolean> deletePromotion(Long id) {
      return promotionManagement.deletePromotion(id);
   }



   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class PromotionDTO {

      private Long id;

      private String title;

      private String fileName;
      private String thumbnailName;

      private String fileUrl;
      private String thumbnailUrl;

      private Boolean isEnabled;

      private List<Long> currentGroupIds;
   }

   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class ListPromotionPagingDTO {

      private List<PromotionDTO> promotions;
      private Long itemCount;
      private Long pageCount;

      private Integer currentPage;
      private Integer pageSize;
   }

   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class AssignGroupsToPromotionDTO {
      private Long promotionId;

      private List<Long> currentGroupIds;

      private List<Long> assignedGroupIds;
      private List<Long> unassignedGroupIds;
      private List<Long> invalidGroupIds;
   }

//   @Data
//   @AllArgsConstructor
//   @NoArgsConstructor
//   public static class UnassignUsersFromPromotionDTO {
//      private Long promotionId;
//
//      private List<Long> unassignedCustomerIds;
//      private List<Long> invalidUserIds;
//   }

   @Mapper(componentModel = "spring")
   public static abstract class PromotionDTOMapper {

      @Autowired
      protected FileUploadManagement fileUploadManagement;

      @Mapping(target = "fileUrl", expression = "java( toFileUrl(promotion) )")
      @Mapping(target = "thumbnailUrl", expression = "java( toThumbnailUrl(promotion) )")
      @Mapping(target = "currentGroupIds", expression = "java( toCurrentGroupIds(promotion) )")
      public abstract PromotionDTO toPromotionDTO(Promotion promotion);


      @Mapping(target = "promotions", expression = "java( toListPromotionDTO(bo) )")
      public abstract ListPromotionPagingDTO toListPromotionPagingDTO(ListPromotionPagingBO bo);


      @Mapping(target = "promotionId", source = "promotion.id")
      @Mapping(target = "currentGroupIds", expression = "java( toCurrentGroupIds(bo) )")
      @Mapping(target = "assignedGroupIds", expression = "java( toAssignedGroupIds(bo) )")
      @Mapping(target = "unassignedGroupIds", expression = "java( toUnassignedGroupIds(bo) )")
      @Mapping(target = "invalidGroupIds", expression = "java( toInvalidGroupIds(bo) )")
      public abstract AssignGroupsToPromotionDTO toAssignUsersToPromotionDTO(AssignGroupsToPromotionBO bo);

      protected List<Long> toCurrentGroupIds(Promotion promotion) {
         return Option.of(promotion.getGroups())
            .toList()
            .flatMap(groups -> List.ofAll(groups).map(Group::getId));
      }

      protected List<Long> toCurrentGroupIds(AssignGroupsToPromotionBO bo) {
         return Option.of(bo.getPromotion().getGroups())
            .toList()
            .flatMap(groups -> List.ofAll(groups).map(Group::getId));
      }

      protected List<Long> toAssignedGroupIds(AssignGroupsToPromotionBO bo) {
         return bo.getAssignedGroups()
            .map(Group::getId);
      }
      protected List<Long> toUnassignedGroupIds(AssignGroupsToPromotionBO bo) {
         return bo.getUnassignedGroups()
            .map(Group::getId);
      }

      protected List<Long> toInvalidGroupIds(AssignGroupsToPromotionBO bo) {
         return bo.getInvalidGroupIds().toList();
      }

      protected List<PromotionDTO> toListPromotionDTO(ListPromotionPagingBO bo) {
         return bo.getPromotions().map(this::toPromotionDTO);
      }


      protected String toFileUrl(Promotion dto) {
         return fileUploadManagement.getDownloadLink(dto.getFsFileName());
      }


      protected String toThumbnailUrl(Promotion bo) {
         return fileUploadManagement.getDownloadLink(bo.getFsThumbnailName());
      }
   }

}
