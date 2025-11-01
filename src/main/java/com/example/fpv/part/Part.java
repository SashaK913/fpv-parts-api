package com.example.fpv.part;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "parts", indexes = {
        @Index(name = "idx_parts_sku", columnList = "sku", unique = true),
        @Index(name = "idx_parts_category", columnList = "category"),
        @Index(name = "idx_parts_brand", columnList = "brand")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Part {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64, unique = true)
    private String sku;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 64)
    private String brand;

    @Column(length = 64, nullable = false)
    private String category;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "stock_qty", nullable = false)
    private Integer stockQty;

    @Column(name = "weight_grams")
    private Integer weightGrams;

   @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate(){ this.createdAt = Instant.now(); }
}
