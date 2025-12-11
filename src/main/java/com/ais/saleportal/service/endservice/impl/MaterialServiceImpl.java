package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.Material;
import com.ais.saleportal.dto.request.MaterialCreateOrUpdateRequestDTO;
import com.ais.saleportal.dto.request.MaterialDetailRequestDTO;
import com.ais.saleportal.dto.request.ObjectCodeMaterialRequestDTO;
import com.ais.saleportal.dto.request.RelatedMaterialRequestDTO;
import com.ais.saleportal.dto.response.MaterialDetailResponseDTO;
import com.ais.saleportal.dto.response.MaterialRelatedResponseDTO;
import com.ais.saleportal.dto.response.MaterialResponseDTO;
import com.ais.saleportal.dto.response.ObjectCodeMaterialResponseDTO;
import com.ais.saleportal.service.endservice.MaterialService;
import com.ais.saleportal.service.manager.MaterialManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialManagement materialManagement;

    @Override
    public List<MaterialResponseDTO> list() {
        return materialManagement.list();
    }

    @Override
    public Try<Object> retrievePromoteList(String sap_api_url) {
        return materialManagement.retrievePromoteList(sap_api_url);
    }

    @Override
    public Try<Material> createOrUpdate(MaterialCreateOrUpdateRequestDTO dto) throws Exception {
        return materialManagement.createOrUpdate(dto);
    }

    @Override
    public Try<MaterialDetailResponseDTO> detail(MaterialDetailRequestDTO dto) {
        return materialManagement.detail(dto);
    }

    @Override
    public List<MaterialRelatedResponseDTO> getRelatedMaterial(RelatedMaterialRequestDTO dto) throws Exception {
        return materialManagement.getRelatedMaterial(dto);
    }

    @Override
    public List<ObjectCodeMaterialResponseDTO> objectCodeMaterial(ObjectCodeMaterialRequestDTO dto) throws Exception {
        return materialManagement.objectCodeMaterial(dto);
    }

//    @Override
//    public Try<Material> update(MaterialUpdateRequestDTO dto) {
//        return null;
//    }


//    @Override
//    public Try<Material> getOne(Long id) {
//        return materialManagement.getOne(id);
//    }
//
//    @Override
//    public Try<Material> create(MaterialCreateRequestDTO dto) throws WriterException, IOException {
//        return materialManagement.create(dto);
//    }
//
//    @Override
//    public Try<Material> update(MaterialUpdateRequestDTO dto) throws WriterException, IOException {
//        return materialManagement.update(dto);
//    }
//
//    @Override
//    public Try<Boolean> delete(Long id) {
//        return materialManagement.delete(id);
//    }
//
//    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - //
//    @Override
//    public List<MaterialResponseDTO> fetchAll() {
//        return materialManagement.fetchAll();
//    }
//
//    @Override
//    public List<Material> fetchByCategory(Long categoryId) {
//        return materialManagement.fetchByCategory(categoryId);
//    }
//
//    @Override
//    public List<MaterialResponseDTO> filter(MaterialFilterRequestDTO dto) {
//        return materialManagement.filter(dto);
//    }
//
//    @Override
//    public Page<Material> fetchPage(FetchPageMaterialRequestDTO dto) {
//        return materialManagement.fetchPage(dto);
//    }
//
//    @Override
//    public List<Statistical.HistoryTransfer> fetchHistoryTransfer(Long id) {
//        return materialManagement.fetchHistoryTransfer(id);
//    }
}
