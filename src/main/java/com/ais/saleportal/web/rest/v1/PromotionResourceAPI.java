package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.service.endservice.PromotionWebService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import io.vavr.collection.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Set;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PromotionResourceAPI {


   private final PromotionWebService promotionWebService;

   public PromotionResourceAPI(PromotionWebService promotionWebService) {
      this.promotionWebService = promotionWebService;
   }

   @PostMapping("/promotion:create")
   public ResponseEntity<?> insertPromotion(
      @RequestPart("content") MultipartFile content,
      @RequestPart("thumbnail") MultipartFile thumbnail,
      @RequestPart("data") PromotionPostDTO dto
   ) throws Throwable {
      return ResponseEntityUtils.processTry(
         promotionWebService.insertPromotion(content, thumbnail, dto.getTitle()));
   }


   @GetMapping("/promotion:list")
   public ResponseEntity<?> listPromotion(
      @RequestParam("page") Integer page,
      @RequestParam("size") Integer size
   ) throws Throwable {
      return ResponseEntityUtils.processTry(
         promotionWebService.listPromotionPaging(page, size));
   }

   @GetMapping("/promotion:details")
   public ResponseEntity<?> detailsPricing(@RequestParam Long id) {
      val res = promotionWebService.detailsPromotion(id);
      return ResponseEntityUtils.processOpt(res);
   }

   @GetMapping("/promotion:listForCustomer")
   public ResponseEntity<?> listPromotionForCustomer(
      @RequestParam("customerId") Long customerId,
      @RequestParam("page") Integer page,
      @RequestParam("size") Integer size
   ) throws Throwable {
      return ResponseEntityUtils.processTry(
         promotionWebService.listPromotionForCustomerPaging(customerId, page, size));
   }

   @PutMapping("/promotion:assignGroups")
   public ResponseEntity<?> assignPromotionToCustomer(
      @RequestBody AssignmentGroupPromotionRequestDTO dto
   ) throws Throwable {
      return ResponseEntityUtils.processTry(promotionWebService.assignUsersToPromotion(dto));
   }

//   @PutMapping("/promotion:unassignCustomers")
//   public ResponseEntity<?> unassignPromotionToCustomer(
//      @RequestParam("customerIds") java.util.List<Long> customerIds,
//      @RequestParam("promotionId") Long promotionId
//
//   ) throws Throwable {
//      return ResponseEntityUtils.processTry(promotionWebService
//         .unassignUsersFromPromotion(List.ofAll(customerIds), promotionId));
//   }

   @PutMapping("/promotion:enable")
   public ResponseEntity<?> enablePromotion(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         promotionWebService.setEnabledPricing(id, true));
   }

   @PutMapping("/promotion:disable")
   public ResponseEntity<?> disablePromotion(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         promotionWebService.setEnabledPricing(id, false));
   }


   @PutMapping("/promotion:delete")
   public ResponseEntity<?> deletePromotion(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         promotionWebService.deletePromotion(id));
   }


   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class PromotionPostDTO {
      private String title;
   }

   @Data
   @AllArgsConstructor
   @NoArgsConstructor
   public static class AssignmentGroupPromotionRequestDTO {
      @NotNull
      private Long id;

      @NotNull
      @Size(min = 0)
      private List<Long> userGroupIds;
   }

}
