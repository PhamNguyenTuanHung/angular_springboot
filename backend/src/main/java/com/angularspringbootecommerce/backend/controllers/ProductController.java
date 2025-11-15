package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.dtos.request.ProductCreation;
import com.angularspringbootecommerce.backend.dtos.response.ApiResponse;
import com.angularspringbootecommerce.backend.dtos.response.ProductResponse;
import com.angularspringbootecommerce.backend.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping()
    public ApiResponse<List<ProductResponse>> getAll() {
        var data = productService.getAllProducts();
        return ApiResponse.<List<ProductResponse>>
                        builder()
                .data(data)
                .message("Successfully retrieved all products")
                .build();
    }


    @PostMapping()
    public ApiResponse<ProductResponse> add(@RequestBody ProductCreation productCreation) {
        var data = productService.add(productCreation);
        return ApiResponse.<ProductResponse>builder()
                .data(data)
                .message("Successfully added product")
                .build();
    }

    @GetMapping("/{productId}")
    public ApiResponse<ProductResponse> getProductById(@PathVariable Integer productId) {
        var data = productService.getProductById(productId);

        return ApiResponse.<ProductResponse>builder()
                .data(data)
                .message("Successfully retrieved product with id " + productId).build();
    }
}
