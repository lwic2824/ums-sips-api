package com.sysco.umssips.api.service;

import com.sysco.umssips.api.dto.request.product.CreateProductRequest;
import com.sysco.umssips.api.dto.response.product.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);

    List<ProductResponse> listProducts(String category);

    ProductResponse getProduct(UUID productId);

    void deleteProduct(UUID productId);
}

