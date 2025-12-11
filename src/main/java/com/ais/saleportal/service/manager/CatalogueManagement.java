package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Catalogue;
import com.ais.saleportal.dto.request.*;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import org.springframework.web.multipart.MultipartFile;

public interface CatalogueManagement {

    Try<Catalogue> insertCatalogue(MultipartFile thumbnail, MultipartFile file, CatalogueRequestDTO dto);

    List<Catalogue> listCatalogue();

    Option<Catalogue> detailCatalogue(Long id);

    Try<Boolean> setEnabledCatalogue(Long id, Boolean isEnabled);

    Try<Boolean> deleteCatalogue(Long id);
}
