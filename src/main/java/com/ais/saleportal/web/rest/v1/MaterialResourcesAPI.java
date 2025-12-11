package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.data.RestResponseUtils;
import com.ais.saleportal.dto.request.MaterialCreateOrUpdateRequestDTO;
import com.ais.saleportal.dto.request.MaterialDetailRequestDTO;
import com.ais.saleportal.dto.request.ObjectCodeMaterialRequestDTO;
import com.ais.saleportal.dto.request.RelatedMaterialRequestDTO;
import com.ais.saleportal.service.endservice.MaterialService;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
@Slf4j
public class MaterialResourcesAPI {

    @Autowired private MaterialService materialService;


    @GetMapping("/material:promoteList")
    public ResponseEntity<?> promoteList(@RequestParam("sap_api_url") String sap_api_url) throws Exception {
        log.info(">>>>> :: Rest request to [material:promoteList] - RequestParams (sap_api_url) = ({})", sap_api_url);
        val result = materialService.retrievePromoteList(sap_api_url);
        return new ResponseEntity<>(result.get(), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('SALE_ADMIN')")
    @PostMapping("/sap/ssi/material:create_update")
    public ResponseEntity<?> create(@RequestBody @Valid MaterialCreateOrUpdateRequestDTO dto) throws Exception {
        log.info(">>>>> Rest request to create material >>>>> : {}", dto);
        val result = materialService.createOrUpdate(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Create material success", 200,
            "Create material failure", 400), HttpStatus.OK
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/material:list")
    public ResponseEntity<?> fetchAll(){
        log.info(">>>>> Rest request to retrieve material list >>>>>");
        val result = materialService.list();
            return new ResponseEntity<>(
            RestResponseUtils.create(result,"Retrieve list of materials success", 200), HttpStatus.OK
        );
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/material:calculate_pricing")
    public ResponseEntity<?> retrieve_detail(@RequestBody @Valid MaterialDetailRequestDTO dto){
        log.info(">>>>> Rest request to get detail material >>>>> : {}", dto);
        val result = materialService.detail(dto);
        return new ResponseEntity<>(
            RestResponseUtils.create(result,"Get detail material success", 200,
            "Get detail material failure", 400), HttpStatus.OK
        );
    }




//    @DeleteMapping("/material:delete/{id}")
//    public ResponseEntity<?> delete(@PathVariable("id") Long id){
//        logger.info(">>>>> Rest request to delete material >>>>> : {}", id);
//        val result = materialService.delete(id);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Delete material success", 200,
//                        "Delete material failure", 500),
//                result.isSuccess() ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR
//        );
//    }

    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //


//    @PostMapping("/material:fetchPage")
//    public ResponseEntity<?> fetchPage(@RequestBody @Valid FetchPageMaterialRequestDTO dto){
//        val result = materialService.fetchPage(dto);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch page material success", 200), HttpStatus.OK
//        );
//    }

//    @GetMapping("/material:fetchByFilter")
//    @GetMapping("/material:fetchByCategory/{categoryId}")
//    public ResponseEntity<?> fetchByCategory(@PathVariable("categoryId") Long categoryId){
//        val result = materialService.fetchByCategory(categoryId);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch all material success", 200), HttpStatus.OK
//        );
//    }

//    @PostMapping("/material:filter")
//    public ResponseEntity<?> filter(@Valid @RequestBody MaterialFilterRequestDTO dto){
//        val result = materialService.filter(dto);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch material filtered success", 200), HttpStatus.OK
//        );
//    }

//    @GetMapping("/material:fetchHistoryTransfer/{id}")
//    public ResponseEntity<?> fetchHistoryTransfer(@PathVariable("id") Long id){
//        val result = materialService.fetchHistoryTransfer(id);
//        return new ResponseEntity<>(
//                RestResponseUtils.create(result,"Fetch history transfer material success", 200), HttpStatus.OK
//        );
//    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/material:related")
    public ResponseEntity<?> relatedMaterial(@RequestBody @Valid RelatedMaterialRequestDTO dto)
            throws Exception {
        log.info(">>>>> Rest request to get relatedMaterial >>>>>}");
        val result
                = materialService.getRelatedMaterial(dto);
                return new ResponseEntity<>(
                RestResponseUtils.create(result,"material:related success", 200), HttpStatus.OK
        );
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/material:objectCode")
    public ResponseEntity<?> objectCodeMaterial(@RequestBody @Valid ObjectCodeMaterialRequestDTO dto)
            throws Exception {
        log.info(">>>>> Rest request to get object Code Material >>>>>}");
        val result
                = materialService.objectCodeMaterial(dto);
        return new ResponseEntity<>(
                RestResponseUtils.create(
                        result,"material:object Code success", 200)
                , HttpStatus.OK
        );
    }
}
