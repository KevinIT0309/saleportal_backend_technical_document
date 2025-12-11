package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.NewsRequestDTO;
import com.ais.saleportal.service.endservice.NewsService;
import com.ais.saleportal.util.TimeProviderUtil;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class NewsResourceAPI {

   private final NewsService newsService;

   public NewsResourceAPI(NewsService newsService) {
      this.newsService = newsService;
   }

   @PostMapping("/news:create")
   public ResponseEntity<?> insertNews(
           @RequestBody NewsRequestDTO dto
   ) throws Throwable {
       return ResponseEntityUtils.processTry(
               newsService.insertNews(dto));
   }

   @PutMapping("/news:update")
   public ResponseEntity<?> updateNews(
           @RequestBody NewsRequestDTO dto
   ) throws Throwable {
      return ResponseEntityUtils.processTry(
              newsService.updateNews(dto));
   }

   @GetMapping("/news:list")
   public ResponseEntity<?> listNews(
           @RequestParam(value = "type", required = false)  String type
           , @RequestParam(value = "from_date", required = false) String fromDate
           , @RequestParam(value = "to_date", required = false) String toDate) {
      val res = newsService.listNews(type
              , TimeProviderUtil.convertStringToDate(fromDate, TimeProviderUtil.patternIso)
              , TimeProviderUtil.convertStringToDate(toDate, TimeProviderUtil.patternIso));
      return ResponseEntityUtils.processList(res);
   }

   @GetMapping("/news:detail")
   public ResponseEntity<?> detailNews(@RequestParam Long id) {
      val res = newsService.detailNews(id);
      return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
   }

   @PutMapping("/news:enable")
   public ResponseEntity<?> enableNews(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              newsService.setEnabledNews(id, true));
   }

   @PutMapping("/news:disable")
   public ResponseEntity<?> disableNews(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              newsService.setEnabledNews(id, false));
   }

   @PutMapping("/news:delete")
   public ResponseEntity<?> deleteNews(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              newsService.deleteNews(id));
   }

}
