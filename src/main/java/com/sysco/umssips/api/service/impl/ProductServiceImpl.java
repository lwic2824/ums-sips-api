package com.sysco.umssips.api.service.impl;

import com.sysco.umssips.api.dto.request.product.CreateProductRequest;
import com.sysco.umssips.api.dto.response.product.ProductResponse;
import com.sysco.umssips.api.entity.ProductEntity;
import com.sysco.umssips.api.enums.ProductStatus;
import com.sysco.umssips.api.exception.ResourceNotFoundException;
import com.sysco.umssips.api.mapper.ProductMapper;
import com.sysco.umssips.api.repository.ProductRepository;
import com.sysco.umssips.api.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {
        ProductEntity entity = productMapper.toEntity(request);
        return productMapper.toResponse(productRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> listProducts(String category) {
        List<ProductEntity> entities;
        if (category != null && !category.isBlank()) {
            entities = productRepository.findByCategoryAndStatusOrderByNameAsc(category, ProductStatus.ACTIVE);
        } else {
            entities = productRepository.findByStatusOrderByNameAsc(ProductStatus.ACTIVE);
        }
        return entities.stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProduct(UUID productId) {
        return productRepository.findById(productId)
                .filter(p -> p.getStatus() != ProductStatus.DELETED)
                .map(productMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Product", productId));
    }

    @Override
    public void deleteProduct(UUID productId) {
        ProductEntity entity = productRepository.findById(productId)
                .filter(p -> p.getStatus() != ProductStatus.DELETED)
                .orElseThrow(() -> new ResourceNotFoundException("Product", productId));
        entity.setStatus(ProductStatus.DELETED);
        productRepository.save(entity);
    }
}

