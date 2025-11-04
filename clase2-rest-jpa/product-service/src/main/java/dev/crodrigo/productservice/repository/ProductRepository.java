package dev.crodrigo.productservice.repository;

import dev.crodrigo.productservice.model.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

  List<Product> findByNameContainingIgnoreCase(String name);
  List<Product> findAllByOrderByNameAsc();
  List<Product> findByNameContainingIgnoreCaseOrderByNameAsc(String name);
}