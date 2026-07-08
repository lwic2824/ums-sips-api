package com.sysco.umssips.api.controller;

import com.sysco.umssips.api.dto.request.product.CreateProductRequest;
import com.sysco.umssips.api.dto.response.product.ProductResponse;
import com.sysco.umssips.api.enums.ProductStatus;
import com.sysco.umssips.api.exception.ResourceNotFoundException;
import com.sysco.umssips.api.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private UUID productId;
    private ProductResponse productResponse;

    @BeforeEach
    void setUp() {
        productId = UUID.randomUUID();
        productResponse = ProductResponse.builder()
                .productId(productId)
                .name("Laptop")
                .category("Electronics")
                .status(ProductStatus.ACTIVE)
                .build();
    }

    @Test
    void createProduct_shouldReturn201() {
        CreateProductRequest request = CreateProductRequest.builder()
                .name("Laptop")
                .category("Electronics")
                .build();
        when(productService.createProduct(any())).thenReturn(productResponse);

        ResponseEntity<ProductResponse> response = productController.createProduct(request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Laptop");
    }

    @Test
    void listProducts_shouldReturn200() {
        when(productService.listProducts(null)).thenReturn(List.of(productResponse));

        ResponseEntity<List<ProductResponse>> response = productController.listProducts(null);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
    }

    @Test
    void getProduct_whenFound_shouldReturn200() {
        when(productService.getProduct(productId)).thenReturn(productResponse);

        ResponseEntity<ProductResponse> response = productController.getProduct(productId);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getProductId()).isEqualTo(productId);
    }

    @Test
    void getProduct_whenNotFound_shouldThrow() {
        when(productService.getProduct(productId))
                .thenThrow(new ResourceNotFoundException("Product", productId));

        assertThatThrownBy(() -> productController.getProduct(productId))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void deleteProduct_shouldReturn204() {
        ResponseEntity<Void> response = productController.deleteProduct(productId);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}