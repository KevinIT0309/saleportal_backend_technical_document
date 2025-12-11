package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Group;
import com.ais.saleportal.domain.Promotion;
import com.ais.saleportal.domain.enumeration.ResourceType;
import com.ais.saleportal.domain.enumeration.RoleName;
import com.ais.saleportal.errors.BaseError;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.GroupRepository;
import com.ais.saleportal.repository.PromotionRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.web.rest.v1.PromotionResourceAPI.AssignmentGroupPromotionRequestDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;

@Service
@Slf4j
public class PromotionManagement {

   private final PromotionRepository promotionRepository;
   private final GroupRepository groupRepository;
   private final UserRepository userRepository;

   private final FileUploadManagement fileUploadManagement;

   public static String errorPromotionNotFound = "Promotion not found";

   public PromotionManagement(PromotionRepository promotionRepository, GroupRepository groupRepository, FileUploadManagement fileUploadManagement, UserRepository userRepository) {
      this.promotionRepository = promotionRepository;
      this.groupRepository = groupRepository;
      this.fileUploadManagement = fileUploadManagement;
      this.userRepository = userRepository;
   }

   @Transactional
   public Try<Promotion> insertPromotion(MultipartFile content, MultipartFile thumbnail, String title) {
      return fileUploadManagement.startTransaction(tx ->
         Try.of(() -> {
            val resourceContent = tx.savePdf(content, ResourceType.PROMOTION_CONTENT)
               .getOrElseThrow(e -> {
                  if (e instanceof BaseError baseError && !baseError.isSystemError()) {
                     val msg = baseError.getMessage();
                     return new ErrorSingle(false, "Error saving Content: " + msg);
                  } else {
                     return e;
                  }
               });

            val resourceThumbnail = tx.saveImage(thumbnail, ResourceType.PROMOTION_THUMBNAIL)
               .getOrElseThrow(e -> {
                  if (e instanceof BaseError baseError && !baseError.isSystemError()) {
                     val msg = baseError.getMessage();
                     return new ErrorSingle(false, "Error saving Thumbnail: " + msg);
                  } else {
                     return e;
                  }
               });

            val newPromotion = new Promotion();

            val now = Instant.now();
            newPromotion.setCreatedBy("");
            newPromotion.setCreatedDate(now);
            newPromotion.setLastModifiedBy("");
            newPromotion.setLastModifiedDate(now);

            newPromotion.setIsEnabled(false);
            newPromotion.setFsFileName(resourceContent.getFsFileName());
            newPromotion.setFsThumbnailName(resourceThumbnail.getFsFileName());
            newPromotion.setTitle(title);
            newPromotion.setFileName(content.getOriginalFilename());
            newPromotion.setThumbnailName(thumbnail.getOriginalFilename());


            return promotionRepository.save(newPromotion);
         })
      );
   }

   @Transactional
   public Try<AssignGroupsToPromotionBO> assignGroupsToPromotion(AssignmentGroupPromotionRequestDTO dto) {

      return Try.of(() -> {
         // Check promotion existence
         val promotion = Option
            .ofOptional(promotionRepository.findById(dto.getId()))
            .getOrElseThrow(() -> new ErrorSingle(false, "Promotion not found"));
         log.debug("promotion {}", promotion);

         val groupIdReqs = dto.getUserGroupIds();
         log.debug("groupIdReqs: {}", groupIdReqs);

         // Fetch valid groups from DB
         val validGroupReqs = List.ofAll(groupRepository.findByIdIn(groupIdReqs.asJava()));
         val validGroupIdReqs = validGroupReqs.map(Group::getId).toSet();

         log.debug("validGroupIdReqs: {}", validGroupIdReqs);

         // Fetch current assigned groups from DB
         val groupPromotionDbs = List.ofAll(promotion.getGroups());
         val groupPromotionDbIds = groupPromotionDbs.map(Group::getId).toSet();

         log.debug("groupPromotionDbIds: {}", groupPromotionDbIds);

         // Do assign/unassign(ing)
         // Groups to be assigned are the groups that are contained inside validGroupReqs but not inside groupPromotionDbIds
         val assignedGroups = validGroupReqs.filter(user -> !groupPromotionDbIds.contains(user.getId()));
         // Groups to be unassigned are the groups that are contained inside groupPromotionDbIds but not inside validGroupReqs
         val unassignedGroups = groupPromotionDbs.filter(user -> !validGroupIdReqs.contains(user.getId()));
         promotion.addGroups(assignedGroups.asJava());
         promotion.removeGroups(unassignedGroups.asJava());

         // Update entity
         val updatedPromotion = promotionRepository.save(promotion);

         // Compute invalid user ids
         val invalidGroupIds = groupIdReqs.filter(userId -> !validGroupIdReqs.contains(userId));

         return new AssignGroupsToPromotionBO(
            updatedPromotion,
            List.ofAll(assignedGroups),
            List.ofAll(unassignedGroups),
            invalidGroupIds.toList());
      });

   }

   @Transactional
   public Try<ListPromotionPagingBO> listPromotionPaging(int page, int size) {
      return Try.of(() -> {

         val pageable = Try.of(() -> PageRequest.of(page, size))
            .getOrElseThrow(e -> new ErrorSingle(false, e.getMessage()));

         val itemCount = promotionRepository.count();
         val pageCount = (itemCount / size) + ((itemCount % size == 0) ? 0 : 1);
         val promotions = List.ofAll(promotionRepository.findAll(pageable));

         return new ListPromotionPagingBO(promotions, itemCount, pageCount, pageable.getPageNumber(), pageable.getPageSize());

      });
   }


   public List<Promotion> listPromotion() {
      return List.ofAll(promotionRepository.findAll());
   }

   @Transactional
   public Option<Promotion> detailsPromotion(Long id) {
      return Option.ofOptional(promotionRepository.findById(id));
   }

   @Transactional
   public Try<ListPromotionPagingBO> listPromotionForCustomerPaging(Long customerId, int page, int size) {
      return Try.of(() -> {

         val isCustomer = userRepository
            .findByIdAndRolesRoleName(customerId, RoleName.ROLE_CUSTOMER)
                 .orElse(userRepository.findByIdAndRolesRoleName(customerId, RoleName.ROLE_CUSTOMER_ORDER))
            .isDefined();

         if (!isCustomer) throw new ErrorSingle(false, "User is not customer");

         val pageable = Try.of(() -> PageRequest.of(page, size))
            .getOrElseThrow(e -> new ErrorSingle(false, e.getMessage()));

         val itemCount = promotionRepository.count();
         val pageCount = (itemCount / size) + ((itemCount % size == 0) ? 0 : 1);
         val promotions = List.ofAll(
            promotionRepository.findAllByGroupsUsersId(customerId, pageable));

         return new ListPromotionPagingBO(promotions, itemCount, pageCount, pageable.getPageNumber(), pageable.getPageSize());

      });
   }



   @Transactional
   public Try<Boolean> deletePromotion(Long id) {
      return Try.of(() -> {
         val deletedPromotion = promotionRepository.findById(id)
            .orElseThrow(() -> new ErrorSingle(false, errorPromotionNotFound));

         if (deletedPromotion.getGroups() != null && deletedPromotion.getGroups().size() > 0){
            deletedPromotion.removeAllGroups();
         }
         promotionRepository.delete(deletedPromotion);

         return Try.of(() -> {
               fileUploadManagement.removeFile(deletedPromotion.getFsFileName()).get();
               fileUploadManagement.removeFile(deletedPromotion.getFsThumbnailName()).get();
               return true;
            })
            .get();

      });
   }

   @Transactional
   public Try<Boolean> setEnabledPromotion(Long id, Boolean isEnabled) {
      return Try.of(() -> {

         val updatedPromotion = promotionRepository.findById(id)
            .map(promotion -> {
               promotion.setIsEnabled(isEnabled);
               return promotion;
            })
            .orElseThrow(() -> new ErrorSingle(false, errorPromotionNotFound));

         val now = Instant.now();
         updatedPromotion.setLastModifiedDate(now);
         promotionRepository.save(updatedPromotion);

         return true;
      });
   }

//   public Try<FetchPdfDTO> fetchPdf(Long id) {
//      return Try.of(() ->
//            promotionRepository.findById(id)
//               .orElseThrow(() -> new ErrorSingle(false, errorPromotionNotFound)))
//         .flatMap(promotion -> fileSystemManagement.loadFile(promotion.getFsFileName())
//         .map(fileDownloadDTO -> new FetchPdfDTO(fileDownloadDTO, promotion.getFileName())));
//   }


   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class AssignGroupsToPromotionBO {
      private Promotion promotion;
      private List<Group> assignedGroups;
      private List<Group> unassignedGroups;
      private List<Long> invalidGroupIds;
   }

   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class ListPromotionPagingBO {
      private List<Promotion> promotions;
      private Long itemCount;
      private Long pageCount;

      private Integer currentPage;
      private Integer pageSize;

   }
}
