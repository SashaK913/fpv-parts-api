package com.example.fpv.part;

import com.example.fpv.part.dto.PartRequest;
import com.example.fpv.part.dto.PartResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parts")
public class PartController {
    private final PartService service;
    public PartController(PartService service){ this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PartResponse create(@RequestBody @Valid PartRequest req){ return service.create(req); }

    @GetMapping
    public Page<PartResponse> list(@RequestParam(required = false) String category,
                                   @RequestParam(required = false) String brand,
                                   @RequestParam(required = false, name="q") String q,
                                   @RequestParam(required = false) Boolean lowStock,
                                   @RequestParam(required = false) Integer threshold,
                                   @RequestParam(defaultValue="0") int page,
                                   @RequestParam(defaultValue="10") int size,
                                   @RequestParam(defaultValue="id,asc") String sort){
        String[] parts = sort.split(",");
        Sort s = parts.length==2 && parts[1].equalsIgnoreCase("desc")
                ? Sort.by(parts[0]).descending()
                : Sort.by(parts[0]).ascending();
        Pageable pageable = PageRequest.of(page, size, s);
        return service.list(category, brand, q, lowStock, threshold, pageable);
    }

    @GetMapping("/{id}")
    public PartResponse get(@PathVariable Long id){ return service.get(id); }

    @PutMapping("/{id}")
    public PartResponse update(@PathVariable Long id, @RequestBody @Valid PartRequest req){ return service.update(id, req); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
