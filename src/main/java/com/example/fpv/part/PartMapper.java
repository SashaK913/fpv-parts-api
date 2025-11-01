package com.example.fpv.part;

import com.example.fpv.part.dto.PartRequest;
import com.example.fpv.part.dto.PartResponse;

public class PartMapper {
    public static Part toEntity(PartRequest r){
        return Part.builder()
                .sku(r.sku())
                .name(r.name())
                .brand(r.brand())
                .category(r.category())
                .price(r.price())
                .stockQty(r.stockQty())
                .weightGrams(r.weightGrams())
                .build();
    }
    public static void updateEntity(Part e, PartRequest r){
        e.setSku(r.sku());
        e.setName(r.name());
        e.setBrand(r.brand());
        e.setCategory(r.category());
        e.setPrice(r.price());
        e.setStockQty(r.stockQty());
        e.setWeightGrams(r.weightGrams());
    }
    public static PartResponse toResponse(Part e){
        return new PartResponse(
                e.getId(), e.getSku(), e.getName(), e.getBrand(), e.getCategory(),
                e.getPrice(), e.getStockQty(), e.getWeightGrams(), e.getCreatedAt()
        );
    }
}
