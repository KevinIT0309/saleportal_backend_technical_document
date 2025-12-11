package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.Pricing;
import com.ais.saleportal.dto.request.PricingRequestDTO;
import com.ais.saleportal.dto.response.PricingResponseDTO;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.PricingManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PricingWebService {

   private final PricingManagement pricingManagement;

   private final PricingResponseDTOMapper pricingResponseDTOMapper;

   public PricingWebService(PricingManagement pricingManagement, PricingResponseDTOMapper pricingResponseDTOMapper) {
      this.pricingManagement = pricingManagement;
      this.pricingResponseDTOMapper = pricingResponseDTOMapper;
   }


   public Try<PricingResponseDTO> insertPricing(MultipartFile file, PricingRequestDTO pricingPostDTO) {
      return pricingManagement.insertPricing(file, pricingPostDTO)
         .map(pricingResponseDTOMapper::toPricingResponseDTO);
   }


   public List<PricingResponseDTO> listPricing() {
      return pricingManagement.listPricing()
         .map(pricingResponseDTOMapper::toPricingResponseDTO);
   }

   public Option<PricingResponseDTO> detailsPricing(Long id) {
      return pricingManagement.detailsPricing(id)
         .map(pricingResponseDTOMapper::toPricingResponseDTO);
   }

   public Try<Boolean> setEnabledPricing(Long id, Boolean isEnabled) {
      return pricingManagement.setEnabledPricing(id, isEnabled);
   }

   public Try<Boolean> deletePricing(Long id) {
      return pricingManagement.deletePricing(id);
   }

   @Mapper(componentModel = "spring")
   public static abstract class PricingResponseDTOMapper {

      @Autowired
      protected FileUploadManagement fileUploadManagement;

      @Mapping(target = "fileUrl", expression = "java( toFileUrl(pricing) )")
      public abstract PricingResponseDTO toPricingResponseDTO(Pricing pricing);

      protected String toFileUrl(Pricing pricing) {
         return fileUploadManagement.getDownloadLink(pricing.getFsFileName());
      }

   }

}
