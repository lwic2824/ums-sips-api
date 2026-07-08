package com.sysco.umssips.api.mapper;

import com.sysco.umssips.api.dto.request.product.CreateProductRequest;
import com.sysco.umssips.api.dto.response.product.ProductResponse;
import com.sysco.umssips.api.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "productId", ignore = true)
    @Mapping(target = "status", ignore = true)
    ProductEntity toEntity(CreateProductRequest request);

    ProductResponse toResponse(ProductEntity entity);
}


