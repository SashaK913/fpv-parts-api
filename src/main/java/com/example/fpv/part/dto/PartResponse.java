package com.example.fpv.part.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record PartResponse(
        Long id,
        String sku,
        String name,
        String brand,
        String category,
        BigDecimal price,
        Integer stockQty,
        Integer weightGrams,
        Instant createdAt
) {}
