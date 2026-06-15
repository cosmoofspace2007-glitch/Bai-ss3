package m3.product_service.service;
import lombok.RequiredArgsConstructor;
import m3.product_service.dto.request.ProductRequestDTO;
import m3.product_service.dto.respone.ProductResponseDTO;
import m3.product_service.entity.Product;
import m3.product_service.exception.ResourceNotFoundException;
import m3.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public ProductResponseDTO create(
            ProductRequestDTO dto){

        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());

        Product saved =
                repository.save(product);

        return new ProductResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getPrice(),
                saved.getStockQuantity()
        );
    }

    public ProductResponseDTO getById(Long id){

        Product product =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product not found with id: " + id
                                ));

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStockQuantity()
        );
    }

    public List<ProductResponseDTO> getAll(){

        return repository.findAll()
                .stream()
                .map(product -> new ProductResponseDTO(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getStockQuantity()
                ))
                .toList();
    }
}
