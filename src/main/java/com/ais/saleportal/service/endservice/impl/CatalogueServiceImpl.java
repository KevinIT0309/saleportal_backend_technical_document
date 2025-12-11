package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.Catalogue;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.CatalogueResponseDTO;
import com.ais.saleportal.service.endservice.CatalogueService;
import com.ais.saleportal.service.manager.CatalogueManagement;
import com.ais.saleportal.service.manager.FileUploadManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CatalogueServiceImpl implements CatalogueService {

    private final CatalogueManagement catalogueManagement;

    private final CatalogueResponseDTOMapper catalogueResponseDTOMapper;

    public Try<CatalogueResponseDTO> insertCatalogue(MultipartFile thumbnail, MultipartFile file, CatalogueRequestDTO dto) {
        return catalogueManagement.insertCatalogue(thumbnail, file, dto)
                .map(catalogueResponseDTOMapper::toDTO);
    }

    public List<CatalogueResponseDTO> listCatalogue() {
        return catalogueManagement.listCatalogue()
                .map(catalogueResponseDTOMapper::toDTO);
    }

    public Option<CatalogueResponseDTO> detailCatalogue(Long id) {
        return catalogueManagement.detailCatalogue(id)
                .map(catalogueResponseDTOMapper::toDTO);
    }

    public Try<Boolean> setEnabledCatalogue(Long id, Boolean isEnabled) {
        return catalogueManagement.setEnabledCatalogue(id, isEnabled);
    }

    public Try<Boolean> deleteCatalogue(Long id) {
        return catalogueManagement.deleteCatalogue(id);
    }

    @Mapper(componentModel = "spring")
    public static abstract class CatalogueResponseDTOMapper {

        @Autowired
        protected FileUploadManagement fileUploadManagement;

        @Mapping(target = "fileUrl", expression = "java( toFileUrl(catalogue) )")
        @Mapping(target = "thumbnailUrl", expression = "java( toThumbnailUrl(catalogue) )")
        public abstract CatalogueResponseDTO toDTO(Catalogue catalogue);

        protected String toFileUrl(Catalogue catalogue) {
            return fileUploadManagement.getDownloadLink(catalogue.getFsFileName());
        }

        protected String toThumbnailUrl(Catalogue catalogue) {
            return fileUploadManagement.getDownloadLink(catalogue.getFsThumbnailName());
        }

    }
}
