package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.CatalogueResponseDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import org.springframework.web.multipart.MultipartFile;

public interface CatalogueService {

    Try<CatalogueResponseDTO> insertCatalogue(MultipartFile thumbnail, MultipartFile file, CatalogueRequestDTO dto);

    List<CatalogueResponseDTO> listCatalogue();

    Option<CatalogueResponseDTO> detailCatalogue(Long id);

    Try<Boolean> setEnabledCatalogue(Long id, Boolean isEnabled);

    Try<Boolean> deleteCatalogue(Long id);

}
