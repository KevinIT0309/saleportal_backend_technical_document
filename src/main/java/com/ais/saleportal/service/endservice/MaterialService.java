package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.Material;
import com.ais.saleportal.dto.request.MaterialCreateOrUpdateRequestDTO;
import com.ais.saleportal.dto.request.MaterialDetailRequestDTO;
import com.ais.saleportal.dto.request.ObjectCodeMaterialRequestDTO;
import com.ais.saleportal.dto.request.RelatedMaterialRequestDTO;
import com.ais.saleportal.dto.response.MaterialDetailResponseDTO;
import com.ais.saleportal.dto.response.MaterialRelatedResponseDTO;
import com.ais.saleportal.dto.response.MaterialResponseDTO;
import com.ais.saleportal.dto.response.ObjectCodeMaterialResponseDTO;
import io.vavr.control.Try;
//import com.ais.saleportal.dto.request.FetchPageMaterialRequestDTO;
//import com.ais.saleportal.dto.request.MaterialCreateRequestDTO;
//import com.ais.saleportal.dto.request.MaterialFilterRequestDTO;
//import com.ais.saleportal.dto.request.MaterialUpdateRequestDTO;
//import com.ais.saleportal.dto.response.MaterialResponseDTO;
//import com.google.zxing.WriterException;
//import com.ais.saleportal.repository.data.Statistical;
//import io.vavr.control.Try;
//import org.springframework.data.domain.Page;
import java.util.List;
import java.util.Map;

public interface MaterialService {

  List<MaterialResponseDTO> list();

  Try<Object> retrievePromoteList(String sap_api_url);

  Try<Material> createOrUpdate(MaterialCreateOrUpdateRequestDTO dto) throws Exception;

  Try<MaterialDetailResponseDTO> detail(MaterialDetailRequestDTO dto);

//    Try<Material> update (MaterialUpdateRequestDTO dto);
//    Material create(Material material);

//    Try<Material> getOne(Long id);
//
//    Try<Material> create(MaterialCreateRequestDTO dto) throws WriterException, IOException;
//
//    Try<Material> update(MaterialUpdateRequestDTO dto) throws WriterException, IOException;
//
//    Try<Boolean> delete(Long id);
//
//    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //
//    List<MaterialResponseDTO> fetchAll();
//
//    List<Material> fetchByCategory(Long categoryId);
//
//    List<MaterialResponseDTO> filter(MaterialFilterRequestDTO dto);
//
//    Page<Material> fetchPage(FetchPageMaterialRequestDTO dto);
//
//    List<Statistical.HistoryTransfer> fetchHistoryTransfer(Long id);

  List<MaterialRelatedResponseDTO> getRelatedMaterial(RelatedMaterialRequestDTO dto)
          throws Exception;

  List<ObjectCodeMaterialResponseDTO> objectCodeMaterial(ObjectCodeMaterialRequestDTO dto )
          throws Exception;
}
