package com.angularspringbootecommerce.backend.dtos.request;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCreation {
    String name;
    String description;
    BigDecimal price;
    int stock;
    String imageUrl;
    long categoryId;
}
