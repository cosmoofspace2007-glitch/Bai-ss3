package m3.product_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.product_service.dto.request.ProductRequestDTO;
import m3.product_service.dto.respone.ProductResponseDTO;
import m3.product_service.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<ProductResponseDTO>
    createProduct(
            @Valid
            @RequestBody ProductRequestDTO dto){

        return ResponseEntity.ok(
                service.create(dto)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO>
    getById(@PathVariable Long id){

        return ResponseEntity.ok(
                service.getById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>>
    getAll(){

        return ResponseEntity.ok(
                service.getAll()
        );
    }
}