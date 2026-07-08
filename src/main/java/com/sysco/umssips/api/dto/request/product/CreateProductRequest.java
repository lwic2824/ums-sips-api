package com.sysco.umssips.api.dto.request.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequest {

    @NotBlank(message = "PRODUCT_NAME_REQUIRED")
    @Size(max = 255, message = "PRODUCT_NAME_TOO_LONG")
    private String name;

    @NotBlank(message = "PRODUCT_CATEGORY_REQUIRED")
    @Size(max = 30, message = "PRODUCT_CATEGORY_TOO_LONG")
    private String category;

    private String description;
}

