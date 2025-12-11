package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.CatalogueRequestDTO;
import com.ais.saleportal.service.endservice.CatalogueService;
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
public class CatalogueResourceAPI {

   private final CatalogueService catalogueService;

   public CatalogueResourceAPI(CatalogueService catalogueService) {
      this.catalogueService = catalogueService;
   }

   @PostMapping("/catalogue:create")
   public ResponseEntity<?> insertCatalogue(
      @RequestPart("thumbnail") MultipartFile thumbnail,
      @RequestPart("file") MultipartFile file,
      @RequestPart("data") CatalogueRequestDTO dto
   ) throws Throwable {
       return ResponseEntityUtils.processTry(
               catalogueService.insertCatalogue(thumbnail, file, dto));
   }

   @GetMapping("/catalogue:list")
   public ResponseEntity<?> listCatalogue() {
      val res = catalogueService.listCatalogue();
      return ResponseEntityUtils.processList(res);
   }

   @GetMapping("/catalogue:detail")
   public ResponseEntity<?> detailCatalogue(@RequestParam Long id) {
      val res = catalogueService.detailCatalogue(id);
      return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
   }

   @PutMapping("/catalogue:enable")
   public ResponseEntity<?> enableCatalogue(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              catalogueService.setEnabledCatalogue(id, true));
   }

   @PutMapping("/catalogue:disable")
   public ResponseEntity<?> disableCatalogue(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              catalogueService.setEnabledCatalogue(id, false));
   }

   @PutMapping("/catalogue:delete")
   public ResponseEntity<?> deleteCatalogue(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              catalogueService.deleteCatalogue(id));
   }

}
