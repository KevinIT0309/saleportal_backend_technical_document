package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Product;
import com.ais.saleportal.dto.request.ProductRequestDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

public interface ProductImageManagement {

    Try<Product> addProductImage(ProductRequestDTO dto);

    List<Product> getProductImages();

    Option<Product> getProductImage(Long id);

    Try<Product> updateProductImage(ProductRequestDTO dto);

    Try<Boolean> deleteProductImage(Long id);

}
