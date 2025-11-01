package com.example.fpv.part.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PartRequest(
        @NotBlank @Size(max=64) String sku,
        @NotBlank @Size(max=255) String name,
        @Size(max=64) String brand,
        @NotBlank @Size(max=64) String category,
        @NotNull @DecimalMin("0.00") BigDecimal price,
        @NotNull @Min(0) Integer stockQty,
        @Min(0) Integer weightGrams
) {}
