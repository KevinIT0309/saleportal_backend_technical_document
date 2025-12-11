package com.ais.saleportal.repository;

import com.ais.saleportal.domain.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage,Long> {

    @Modifying
    @Query("update ProductImage set isActive = false  where product.id = :id")
    void deleteAllByProductId(@Param("id") Long productId);
}
