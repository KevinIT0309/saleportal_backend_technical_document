package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.ProductRequestDTO;
import com.ais.saleportal.service.endservice.ProductImageService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductImageResourceAPI {

   private final ProductImageService productImageService;

   public ProductImageResourceAPI(ProductImageService productImageService) {
      this.productImageService = productImageService;
   }

   @PostMapping("/product-image/create")
   public ResponseEntity<?> addProductImage(
           @RequestBody ProductRequestDTO dto
   ) throws Throwable {
       return ResponseEntityUtils.processTry(
               productImageService.addProductImage(dto));
   }

   @GetMapping("/product-image/list")
   public ResponseEntity<?> getProductImages() {
      val res = productImageService.getProductImages();
      return ResponseEntityUtils.processList(res);
   }

   @GetMapping("/product-image/detail")
   public ResponseEntity<?> getProductImage(@RequestParam Long id) {
      val res = productImageService.getProductImage(id);
      return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
   }

   @PutMapping("/product-image/update")
   public ResponseEntity<?> updateProductImage(
           @RequestBody ProductRequestDTO dto
   ) throws Throwable {
      return ResponseEntityUtils.processTry(
              productImageService.updateProductImage(dto));
   }

   @PutMapping("/product-image/delete")
   public ResponseEntity<?> deleteTicket(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              productImageService.deleteProductImage(id));
   }
}
