package com.angularspringbootecommerce.backend.dtos;

import com.angularspringbootecommerce.backend.models.mysql.Product;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemDto {
    private Integer productId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subTotal;
    private String imageUrl;
}