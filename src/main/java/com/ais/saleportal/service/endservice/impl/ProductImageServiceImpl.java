package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.Product;
import com.ais.saleportal.domain.ProductImage;
import com.ais.saleportal.dto.request.ProductRequestDTO;
import com.ais.saleportal.dto.response.ProductImageResponseDTO;
import com.ais.saleportal.dto.response.ProductResponseDTO;
import com.ais.saleportal.service.endservice.ProductImageService;
import com.ais.saleportal.service.manager.ProductImageManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductImageServiceImpl implements ProductImageService {

    private final ProductImageManagement productImageManagement;

    private final ResponseDTOMapper responseDTOMapper;

    public Try<ProductResponseDTO> addProductImage(ProductRequestDTO dto) {
        return productImageManagement.addProductImage(dto)
                .map(responseDTOMapper::toDTO);
    }

    public List<ProductResponseDTO> getProductImages() {
        return productImageManagement.getProductImages()
                .map(responseDTOMapper::toDTO);
    }

    public Option<ProductResponseDTO> getProductImage(Long id) {
        return productImageManagement.getProductImage(id)
                .map(responseDTOMapper::toDTO);
    }

    public Try<ProductResponseDTO> updateProductImage(ProductRequestDTO dto) {
        return productImageManagement.updateProductImage(dto)
                .map(responseDTOMapper::toDTO);
    }

    public Try<Boolean> deleteProductImage(Long id) {
        return productImageManagement.deleteProductImage(id);
    }

    @Mapper(componentModel = "spring")
    public abstract static class ResponseDTOMapper {

        @Mapping(target = "images", source = "images", qualifiedByName = "filterActiveImages")
        public abstract ProductResponseDTO toDTO(Product product);

        @Named("filterActiveImages")
        protected java.util.List<ProductImageResponseDTO> filterActiveImages(java.util.List<ProductImage> images) {
            if (images == null) {
                return new java.util.ArrayList<>();
            }
            return images.stream()
                    .filter(ProductImage::getIsActive)
                    .map(this::mapToDTO)
                    .collect(Collectors.toList());
        }

        public abstract ProductImageResponseDTO mapToDTO(ProductImage image);
    }
}
