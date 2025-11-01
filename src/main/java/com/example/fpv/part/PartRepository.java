package com.example.fpv.part;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PartRepository extends JpaRepository<Part, Long> {
    Optional<Part> findBySku(String sku);
    Page<Part> findByCategoryIgnoreCase(String category, Pageable pageable);
    Page<Part> findByBrandIgnoreCase(String brand, Pageable pageable);
    Page<Part> findByNameContainingIgnoreCase(String q, Pageable pageable);
    Page<Part> findByStockQtyLessThanEqual(Integer stockQty, Pageable pageable);
}
