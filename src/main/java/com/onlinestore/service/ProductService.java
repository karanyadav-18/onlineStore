package com.onlinestore.service;

import com.onlinestore.dto.ProductDto;
import com.onlinestore.entity.Product;
import java.util.List;

public interface ProductService {
    List<ProductDto> getAllProducts();
    ProductDto getProductById(Long id);
    Product getProductEntityById(Long id);
    List<ProductDto> searchProducts(String query);
    List<ProductDto> getProductsByCategory(String category);
    Product saveProduct(Product product);
}
