package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.dtos.CartDto;
import com.angularspringbootecommerce.backend.dtos.request.CartItemRequest;
import com.angularspringbootecommerce.backend.dtos.response.ApiResponse;
import com.angularspringbootecommerce.backend.dtos.response.CartResponse;
import com.angularspringbootecommerce.backend.mappers.CartMapper;
import com.angularspringbootecommerce.backend.services.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("api/v1/cart")
public class CartController {

    private final CartService cartService;
    private final CartMapper cartMapper;

    @GetMapping()
    public ApiResponse<CartResponse> getCart(Authentication authentication) {
        CartDto cartDto = cartService.getCart(authentication);
        return ApiResponse.<CartResponse>builder()
                .data(cartMapper.toCartResponse(cartDto))
                .code(HttpStatus.OK.value())
                .message("Lấy giỏ hàng thành công")
                .build();
    }

    @PostMapping("/items")
    public ApiResponse<CartResponse> addItemToCart(@Valid @RequestBody CartItemRequest cartItemRequest, Authentication authentication) {
        CartDto cartDto = cartService.addItemToCart(
                cartItemRequest.getProductId(), cartItemRequest.getQuantity(),authentication);
        return ApiResponse.<CartResponse>builder()
                .data(cartMapper.toCartResponse(cartDto))
                .code(HttpStatus.OK.value())
                .message("Thêm vào hàng thành công")
                .build();
    }

    @PutMapping("/items")
    public ApiResponse<CartResponse> updateQuantityItem(@Valid @RequestBody CartItemRequest cartItemRequest, Authentication authentication) {
        CartDto cartDto = cartService.updateQuantityItem( cartItemRequest.getProductId(), cartItemRequest.getQuantity(),authentication);
        return ApiResponse.<CartResponse>builder()
                .data(cartMapper.toCartResponse(cartDto))
                .code(HttpStatus.OK.value())
                .message("Cập nhật số lượng sản phẩm thành công")
                .build();
    }

    @DeleteMapping("/items")
    public ApiResponse<CartResponse> removeItemFromCart( @Valid @RequestBody CartItemRequest cartItemRequest,Authentication authentication) {
        CartDto cartDto = cartService.removeItemFromCart( cartItemRequest.getProductId(),authentication);
        return ApiResponse.<CartResponse>builder()
                .data(cartMapper.toCartResponse(cartDto))
                .code(HttpStatus.OK.value())
                .message("Xóa sản phẩm khỏi giỏ hàng thành công")
                .build();
    }

    @GetMapping("/count")
    public Integer getCartCount(Authentication authentication) {
        return cartService.getNumberOfItemsInCart(authentication);
    }
}
