package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.PricingRequestDTO;
import com.ais.saleportal.service.endservice.PricingWebService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PricingResourceAPI {

   private final PricingWebService pricingWebService;

   public PricingResourceAPI(PricingWebService pricingWebService) {
      this.pricingWebService = pricingWebService;
   }

   @PostMapping("/pricing:create")
   public ResponseEntity<?> insertPricing(
      @RequestPart("file") MultipartFile file,
      @RequestPart("data") PricingRequestDTO dto
   ) throws Throwable {
       return ResponseEntityUtils.processTry(
          pricingWebService.insertPricing(file, dto));
   }

   @GetMapping("/pricing:list")
   public ResponseEntity<?> listPricing() {
      val res = pricingWebService.listPricing();
      return ResponseEntityUtils.processList(res);
   }

   @GetMapping("/pricing:details")
   public ResponseEntity<?> detailsPricing(@RequestParam Long id) {
      val res = pricingWebService.detailsPricing(id);
      return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
   }

   @PutMapping("/pricing:enable")
   public ResponseEntity<?> enablePricing(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         pricingWebService.setEnabledPricing(id, true));
   }

   @PutMapping("/pricing:disable")
   public ResponseEntity<?> disablePricing(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         pricingWebService.setEnabledPricing(id, false));
   }

   @PutMapping("/pricing:delete")
   public ResponseEntity<?> deletePricing(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
         pricingWebService.deletePricing(id));
   }

}
