package com.angularspringbootecommerce.backend.mappers;


import com.angularspringbootecommerce.backend.dtos.request.ProductCreation;
import com.angularspringbootecommerce.backend.dtos.response.ProductResponse;
import com.angularspringbootecommerce.backend.models.mysql.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toProduct(ProductCreation productCreation);
    ProductResponse toProductResponse(Product product);
}
