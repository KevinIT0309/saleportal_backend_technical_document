package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.Product;
import com.ais.saleportal.domain.ProductImage;
import com.ais.saleportal.dto.request.ProductImageRequestDTO;
import com.ais.saleportal.dto.request.ProductRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.ProductImageRepository;
import com.ais.saleportal.repository.ProductRepository;
import com.ais.saleportal.service.manager.ProductImageManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ProductImageManagementImpl implements ProductImageManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final ProductRepository productRepository;

    private final ProductImageRepository productImageRepository;

    public static String errorNotFound = "Product not found";

    @Transactional
    public Try<Product> addProductImage(ProductRequestDTO dto) {
      return Try.of(() -> {

          Product product = new Product();

          val now = Instant.now();
          product.setCreatedBy("");
          product.setCreatedDate(now);
          product.setLastModifiedBy("");
          product.setLastModifiedDate(now);

          product.setMaterialNumber(dto.getMaterialNumber());
          product.setSalesMatNumber(dto.getSalesMatNumber());

          Product result = productRepository.save(product);
          //
          result.setImages(createOrUpdateImage(result, dto.getImages()));
          //
          return result;

      });
    }

    public List<Product> getProductImages() {
        return List.ofAll(productRepository.findAll());
    }

    public Option<Product> getProductImage(Long id) {
        return Option.ofOptional(productRepository.findById(id));
    }

    @Transactional
    public Try<Product> updateProductImage(ProductRequestDTO dto) {
        return Try.of(() -> {

            val updatedProduct = productRepository.findById(dto.getId())
                    .map(product -> {
                        product.setMaterialNumber(dto.getMaterialNumber());
                        product.setSalesMatNumber(dto.getSalesMatNumber());
                        return product;
                    })
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));
            val now = Instant.now();
            updatedProduct.setLastModifiedDate(now);

            Product result = productRepository.save(updatedProduct);
            //
            result.setImages(createOrUpdateImage(result, dto.getImages()));
            //
            return result;

        });
    }

    private java.util.List<ProductImage> createOrUpdateImage(Product product, java.util.List<ProductImageRequestDTO> images) {
        productImageRepository.deleteAllByProductId(product.getId());
        java.util.List<ProductImage> results = new java.util.ArrayList<>();
        for (int i = 0; i < images.size(); i++) {
            ProductImage productImage = new ProductImage();

            val now = Instant.now();
            productImage.setCreatedBy("");
            productImage.setCreatedDate(now);
            productImage.setLastModifiedBy("");
            productImage.setLastModifiedDate(now);

            productImage.setProduct(product);
            productImage.setUrl(images.get(i).getUrl());
            productImage.setUrlId(images.get(i).getUrlId());
            productImage.setIsActive(true);


            results.add(productImageRepository.save(productImage));
        }
        return results;
    }

    @Transactional
    public Try<Boolean> deleteProductImage(Long id) {
        return Try.of(() -> {
            val product = productRepository.findById(id)
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));

            productRepository.delete(product);

            return true;

        });
    }

}