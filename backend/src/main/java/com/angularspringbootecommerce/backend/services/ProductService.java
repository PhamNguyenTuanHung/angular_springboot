package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.dtos.request.ProductCreation;
import com.angularspringbootecommerce.backend.dtos.response.ProductResponse;
import com.angularspringbootecommerce.backend.mappers.ProductMapper;
import com.angularspringbootecommerce.backend.models.mysql.Category;
import com.angularspringbootecommerce.backend.models.mysql.Product;
import com.angularspringbootecommerce.backend.repository.CategoryRepository;
import com.angularspringbootecommerce.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }


    public ProductResponse getProductById(Integer productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + productId));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse add(ProductCreation productCreation) {
        Product product = productMapper.toProduct(productCreation);
        Category category = categoryRepository.findById(productCreation.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);
        Product savedProduct = productRepository.save(product);
        return productMapper.toProductResponse(savedProduct);
    }
}

