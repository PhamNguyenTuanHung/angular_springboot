package com.angularspringbootecommerce.backend.dtos.response;

import com.angularspringbootecommerce.backend.dtos.CartItemDto;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CartResponse {
    private Integer cartId;
    private String userId;
    private BigDecimal totalPrice;
    private List<CartItemDto> cartItems;
}