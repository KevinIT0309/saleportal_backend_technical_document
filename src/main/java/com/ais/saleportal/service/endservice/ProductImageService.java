package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.ProductRequestDTO;
import com.ais.saleportal.dto.response.ProductResponseDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

public interface ProductImageService {

    Try<ProductResponseDTO> addProductImage(ProductRequestDTO dto);

    List<ProductResponseDTO> getProductImages();

    Option<ProductResponseDTO> getProductImage(Long id);

    Try<ProductResponseDTO> updateProductImage(ProductRequestDTO dto);

    Try<Boolean> deleteProductImage(Long id);
}
