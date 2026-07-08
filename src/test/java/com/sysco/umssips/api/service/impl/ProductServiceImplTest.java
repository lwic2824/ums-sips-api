package com.sysco.umssips.api.service.impl;

import com.sysco.umssips.api.dto.request.product.CreateProductRequest;
import com.sysco.umssips.api.dto.response.product.ProductResponse;
import com.sysco.umssips.api.entity.ProductEntity;
import com.sysco.umssips.api.enums.ProductStatus;
import com.sysco.umssips.api.exception.ResourceNotFoundException;
import com.sysco.umssips.api.mapper.ProductMapper;
import com.sysco.umssips.api.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    private UUID productId;
    private ProductEntity productEntity;
    private ProductResponse productResponse;

    @BeforeEach
    void setUp() {
        productId = UUID.randomUUID();
        productEntity = ProductEntity.builder()
                .productId(productId)
                .name("Test Product")
                .category("Electronics")
                .status(ProductStatus.ACTIVE)
                .build();
        productResponse = ProductResponse.builder()
                .productId(productId)
                .name("Test Product")
                .category("Electronics")
                .status(ProductStatus.ACTIVE)
                .build();
    }

    @Test
    void createProduct_shouldReturnCreatedProduct() {
        CreateProductRequest request = CreateProductRequest.builder()
                .name("Test Product")
                .category("Electronics")
                .build();
        when(productMapper.toEntity(request)).thenReturn(productEntity);
        when(productRepository.save(productEntity)).thenReturn(productEntity);
        when(productMapper.toResponse(productEntity)).thenReturn(productResponse);

        ProductResponse result = productService.createProduct(request);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Test Product");
        verify(productRepository).save(productEntity);
    }

    @Test
    void listProducts_withCategory_shouldReturnFilteredList() {
        when(productRepository.findByCategoryAndStatusOrderByNameAsc("Electronics", ProductStatus.ACTIVE))
                .thenReturn(List.of(productEntity));
        when(productMapper.toResponse(productEntity)).thenReturn(productResponse);

        List<ProductResponse> result = productService.listProducts("Electronics");

        assertThat(result).hasSize(1);
    }

    @Test
    void listProducts_withoutCategory_shouldReturnAll() {
        when(productRepository.findByStatusOrderByNameAsc(ProductStatus.ACTIVE))
                .thenReturn(List.of(productEntity));
        when(productMapper.toResponse(productEntity)).thenReturn(productResponse);

        List<ProductResponse> result = productService.listProducts(null);

        assertThat(result).hasSize(1);
    }

    @Test
    void getProduct_whenFound_shouldReturn() {
        when(productRepository.findById(productId)).thenReturn(Optional.of(productEntity));
        when(productMapper.toResponse(productEntity)).thenReturn(productResponse);

        ProductResponse result = productService.getProduct(productId);

        assertThat(result).isNotNull();
        assertThat(result.getProductId()).isEqualTo(productId);
    }

    @Test
    void getProduct_whenNotFound_shouldThrow() {
        when(productRepository.findById(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProduct(productId))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void deleteProduct_whenFound_shouldSoftDelete() {
        when(productRepository.findById(productId)).thenReturn(Optional.of(productEntity));
        when(productRepository.save(any())).thenReturn(productEntity);

        productService.deleteProduct(productId);

        assertThat(productEntity.getStatus()).isEqualTo(ProductStatus.DELETED);
        verify(productRepository).save(productEntity);
    }

    @Test
    void deleteProduct_whenNotFound_shouldThrow() {
        when(productRepository.findById(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.deleteProduct(productId))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
