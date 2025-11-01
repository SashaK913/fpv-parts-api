package com.example.fpv.part;

import com.example.fpv.exception.NotFoundException;
import com.example.fpv.part.dto.PartRequest;
import com.example.fpv.part.dto.PartResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class PartService {
    private final PartRepository repo;
    public PartService(PartRepository repo){ this.repo = repo; }

    public PartResponse create(PartRequest r){
        return PartMapper.toResponse(repo.save(PartMapper.toEntity(r)));
    }

    @Transactional(readOnly = true)
    public Page<PartResponse> list(String category, String brand, String q, Boolean lowStock, Integer threshold, Pageable pageable){
        if (category != null && !category.isBlank()) return repo.findByCategoryIgnoreCase(category, pageable).map(PartMapper::toResponse);
        if (brand != null && !brand.isBlank()) return repo.findByBrandIgnoreCase(brand, pageable).map(PartMapper::toResponse);
        if (q != null && !q.isBlank()) return repo.findByNameContainingIgnoreCase(q, pageable).map(PartMapper::toResponse);
        if (Boolean.TRUE.equals(lowStock)) {
            int t = (threshold != null ? threshold : 5);
            return repo.findByStockQtyLessThanEqual(t, pageable).map(PartMapper::toResponse);
        }
        return repo.findAll(pageable).map(PartMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public PartResponse get(Long id){
        Part e = repo.findById(id).orElseThrow(() -> new NotFoundException("Part not found: " + id));
        return PartMapper.toResponse(e);
    }

    public PartResponse update(Long id, PartRequest r){
        Part e = repo.findById(id).orElseThrow(() -> new NotFoundException("Part not found: " + id));
        PartMapper.updateEntity(e, r);
        return PartMapper.toResponse(repo.save(e));
    }

    public void delete(Long id){
        if (!repo.existsById(id)) throw new NotFoundException("Part not found: " + id);
        repo.deleteById(id);
    }
}
