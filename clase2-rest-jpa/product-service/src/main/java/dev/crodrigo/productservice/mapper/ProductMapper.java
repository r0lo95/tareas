package dev.crodrigo.productservice.mapper;

import dev.crodrigo.productservice.dto.ProductRequest;
import dev.crodrigo.productservice.dto.ProductResponse;
import dev.crodrigo.productservice.model.Product;

public final class ProductMapper {

  private ProductMapper() {
  }

  public static ProductResponse toResponse(Product product) {
    return new ProductResponse(
        product.getId(),
        product.getName(),
        product.getDescription(),
        product.getPrice(),
        product.getStock(),
        product.getCreatedAt(),
        product.getUpdatedAt()
    );
  }

  public static void updateEntity(ProductRequest request, Product entity) {
    entity.setName(request.name());
    entity.setDescription(request.description());
    entity.setPrice(request.price());
    entity.setStock(request.stock());
  }
}