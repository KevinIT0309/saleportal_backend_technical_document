//package com.ais.saleportal.web.rest.v1;
//
//import com.ais.saleportal.service.endservice.UserWebService;
//import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//@RestController
//@RequestMapping("/api/v1")
//@CrossOrigin(origins = "*", maxAge = 3600)
//public class FileUploadResourceAPI {
//
//   private final UserWebService userWebService;
//
//   public FileUploadResourceAPI(UserWebService userWebService) {
//      this.userWebService = userWebService;
//   }
//
//   @PostMapping("/user:uploadAvatar")
//   public ResponseEntity<?> uploadAvatar(@RequestParam("userId") Long userId, @RequestPart("file") MultipartFile file ) throws Throwable {
//      return ResponseEntityUtils.processTry(userWebService.uploadAvatar(userId, file));
//   }
//
//}
