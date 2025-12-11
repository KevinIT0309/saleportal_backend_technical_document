package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.*;
import com.ais.saleportal.domain.enumeration.*;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.*;
import com.ais.saleportal.service.manager.CatalogueManagement;
import com.ais.saleportal.service.manager.FileUploadManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class CatalogueManagementImpl implements CatalogueManagement {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  private final CatalogueRepository catalogueRepository;

  private final FileUploadManagement fileUploadManagement;

    public static String errorNotFound = "Catalogue not found";

  @Transactional
    public Try<Catalogue> insertCatalogue(MultipartFile thumbnail, MultipartFile file, CatalogueRequestDTO dto) {
        return fileUploadManagement.startTransaction(tx ->
            Try.of(() -> {

              val resourceFile = tx.savePdf(file, ResourceType.CATEGORY_CONTENT).get();
              val resourceThumbnail = tx.saveImage(thumbnail, ResourceType.CATEGORY_THUMBNAIL).get();

              val newCatalogue = new Catalogue();

              val now = Instant.now();
              newCatalogue.setCreatedBy("");
              newCatalogue.setCreatedDate(now);
              newCatalogue.setLastModifiedBy("");
              newCatalogue.setLastModifiedDate(now);

              newCatalogue.setIsEnabled(false);
              newCatalogue.setFsFileName(resourceFile.getFsFileName());
              newCatalogue.setFileName(file.getOriginalFilename());
              newCatalogue.setFsThumbnailName(resourceThumbnail.getFsFileName());
              newCatalogue.setThumbnailName(thumbnail.getOriginalFilename());
              newCatalogue.setTitle(dto.getTitle());
              newCatalogue.setBrandName(dto.getBrandName());
              newCatalogue.setObjectType(ObjectType.valueOf(dto.getObjectType()));

              return catalogueRepository.save(newCatalogue);

            })
        );
    }

    public List<Catalogue> listCatalogue() {
        return List.ofAll(catalogueRepository.findAll());
    }

    public Option<Catalogue> detailCatalogue(Long id) {
        return Option.ofOptional(catalogueRepository.findById(id));
    }

    @Transactional
    public Try<Boolean> setEnabledCatalogue(Long id, Boolean isEnabled) {
        return Try.of(() -> {

            val updatedCatalogue = catalogueRepository.findById(id)
                    .map(catalogue -> {
                        catalogue.setIsEnabled(isEnabled);
                        return catalogue;
                    })
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));
            val now = Instant.now();
            updatedCatalogue.setLastModifiedDate(now);
            catalogueRepository.save(updatedCatalogue);

            return true;
        });
    }

    @Transactional
    public Try<Boolean> deleteCatalogue(Long id) {
        return Try.of(() -> {
            val deletedCatalogue = catalogueRepository.findById(id)
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));

            catalogueRepository.delete(deletedCatalogue);

            return fileUploadManagement.removeFile(deletedCatalogue.getFsFileName())
                    .get();

        });
    }

}