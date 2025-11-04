package dev.crodrigo.productservice.Service;

import dev.crodrigo.productservice.dto.ProductRequest;
import dev.crodrigo.productservice.dto.ProductResponse;
import dev.crodrigo.productservice.exception.ResourceNotFoundException;
import dev.crodrigo.productservice.mapper.ProductMapper;
import dev.crodrigo.productservice.model.Product;
import dev.crodrigo.productservice.repository.ProductRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

  private final ProductRepository repository;

  public ProductService(ProductRepository repository) {
    this.repository = repository;
  }

  public List<ProductResponse> findAll(String name) {
    List<Product> products = (name == null || name.isBlank())
        ? repository.findAll()
        : repository.findByNameContainingIgnoreCaseOrderByNameAsc(name);
    return products.stream()
        .map(ProductMapper::toResponse)
        .collect(Collectors.toList());
  }

  public ProductResponse findById(Long id) {
    Product product = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " no encontrado"));
    return ProductMapper.toResponse(product);
  }

  public ProductResponse create(ProductRequest request) {
    Product product = new Product();
    ProductMapper.updateEntity(request, product);
    Product saved = repository.save(product);
    return ProductMapper.toResponse(saved);
  }

  public ProductResponse update(Long id, ProductRequest request) {
    Product product = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto " + id + " no encontrado"));
    ProductMapper.updateEntity(request, product);
    return ProductMapper.toResponse(product);
  }

  public void delete(Long id) {
    if (!repository.existsById(id)) {
      throw new ResourceNotFoundException("Producto " + id + " no encontrado");
    }
    repository.deleteById(id);
  }
}