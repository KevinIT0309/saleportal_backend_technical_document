package com.ais.saleportal.service.manager;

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

import java.util.List;
import java.util.Map;

public interface MaterialManagement {

  List<MaterialResponseDTO> list();

  Try<Object> retrievePromoteList(String sap_api_url);

  Try<Material> createOrUpdate(MaterialCreateOrUpdateRequestDTO dto) throws Exception;

  Try<MaterialDetailResponseDTO> detail(MaterialDetailRequestDTO dto);

//    Try<Material> update (MaterialUpdateRequestDTO dto);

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

  List<MaterialRelatedResponseDTO> getRelatedMaterial(RelatedMaterialRequestDTO dto) throws Exception;

  List<ObjectCodeMaterialResponseDTO> objectCodeMaterial(ObjectCodeMaterialRequestDTO dto) throws Exception;

}
