package com.sysco.umssips.api.repository;

import com.sysco.umssips.api.entity.ProductEntity;
import com.sysco.umssips.api.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {

    List<ProductEntity> findByStatusOrderByNameAsc(ProductStatus status);

    List<ProductEntity> findByCategoryAndStatusOrderByNameAsc(String category, ProductStatus status);
}

