package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Pricing;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.domain.enumeration.ResourceType;
import com.ais.saleportal.dto.request.PricingRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.PricingRepository;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.val;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;


@Service
public class PricingManagement {

   private final PricingRepository pricingRepository;

   private final FileUploadManagement fileUploadManagement;

   public static String errorPricingNotFound = "Pricing not found";

   public PricingManagement(PricingRepository pricingRepository, FileUploadManagement fileUploadManagement) {
      this.pricingRepository = pricingRepository;
      this.fileUploadManagement = fileUploadManagement;
   }

   @Transactional
   public Try<Pricing> insertPricing(MultipartFile file, PricingRequestDTO pricingRequestDTO) {
      return fileUploadManagement.startTransaction(tx ->
         Try.of(() -> {

            val resource = tx.savePdf(file, ResourceType.PRICING_CONTENT).get();

            val newPricing = new Pricing();

            val now = Instant.now();
            newPricing.setCreatedBy("");
            newPricing.setCreatedDate(now);
            newPricing.setLastModifiedBy("");
            newPricing.setLastModifiedDate(now);

            newPricing.setIsEnabled(false);
            newPricing.setFsFileName(resource.getFsFileName());
            newPricing.setTitle(pricingRequestDTO.getTitle());
            newPricing.setFileName(file.getOriginalFilename());
            newPricing.setBrandName(pricingRequestDTO.getBrandName());
            newPricing.setObjectType(ObjectType.valueOf(pricingRequestDTO.getObjectType()));

            return pricingRepository.save(newPricing);

         })
      );
   }


   public List<Pricing> listPricingWithPaging(Pageable paging) {
      return List.ofAll(pricingRepository.findAll(paging));
   }

   public List<Pricing> listPricing() {
      return List.ofAll(pricingRepository.findAll());
   }

   public Option<Pricing> detailsPricing(Long id) {
      return Option.ofOptional(pricingRepository.findById(id));
   }

   @Transactional
   public Try<Boolean> setEnabledPricing(Long id, Boolean isEnabled) {
      return Try.of(() -> {

         val updatedPricing = pricingRepository.findById(id)
            .map(pricing -> {
               pricing.setIsEnabled(isEnabled);
               return pricing;
            })
            .orElseThrow(() -> new ErrorSingle(false, errorPricingNotFound));
         val now = Instant.now();
         updatedPricing.setLastModifiedDate(now);
         pricingRepository.save(updatedPricing);

         return true;
      });
   }

   @Transactional
   public Try<Boolean> deletePricing(Long id) {
      return Try.of(() -> {
         val deletedPricing = pricingRepository.findById(id)
            .orElseThrow(() -> new ErrorSingle(false, errorPricingNotFound));

         pricingRepository.delete(deletedPricing);

         return fileUploadManagement.removeFile(deletedPricing.getFsFileName())
            .get();

      });
   }

//   public Try<FetchPdfDTO> fetchPdf(Long id) {
//      return Try.of(() ->
//            pricingRepository.findById(id)
//               .orElseThrow(() -> new ErrorSingle(false, errorPricingNotFound)))
//         .flatMap(pricing -> fileSystemManagement.loadFile(pricing.getFsFileName())
//         .map(fileDownloadDTO -> new FetchPdfDTO(fileDownloadDTO, pricing.getFileName())));
//   }


//   @Data
//   @AllArgsConstructor
//   public static class FetchPdfDTO {
//      private FileDownloadDTO fileDownload;
//      private String fileName;
//   }
}
