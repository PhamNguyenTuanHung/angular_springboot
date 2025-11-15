package com.angularspringbootecommerce.backend.dtos.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CartItemRequest {
    Integer productId;
    Integer quantity;
}
