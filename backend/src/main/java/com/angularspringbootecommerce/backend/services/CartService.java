package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.dtos.CartDto;
import com.angularspringbootecommerce.backend.dtos.CartItemDto;
import com.angularspringbootecommerce.backend.exceptions.AppException;
import com.angularspringbootecommerce.backend.models.mysql.*;
import com.angularspringbootecommerce.backend.repository.CartItemRepository;
import com.angularspringbootecommerce.backend.repository.CartRepository;
import com.angularspringbootecommerce.backend.repository.ProductRepository;
import com.angularspringbootecommerce.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    // ===================== HELPERS =====================
    private User getCurrentUser(Authentication authentication) {
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new AppException("User not found", HttpStatus.NOT_FOUND));
    }

    private Cart getUserCart(User user) {
        return cartRepository.findCartByUser(user)
                .orElseThrow(() -> new AppException("Cart not found", HttpStatus.NOT_FOUND));
    }

    private BigDecimal calculateTotalPrice(List<CartItem> cartItems) {
        return cartItems.stream()
                .map(item -> item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    private List<CartItemDto> getCartItemDto(Cart cart) {
        return cart.getCartItems().stream().map(item -> {
            CartItemDto dto = new CartItemDto();
            dto.setProductId(item.getProduct().getId());
            dto.setProductName(item.getProduct().getName());
            dto.setImageUrl(item.getProduct().getImageUrl());
            dto.setPrice(item.getProduct().getPrice());
            dto.setQuantity(item.getQuantity());
            dto.setSubTotal(item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()))
                    .setScale(2, RoundingMode.HALF_UP));
            return dto;
        }).collect(Collectors.toList());
    }

    // ===================== SERVICE METHODS =====================

    public CartDto getCart(Authentication authentication) {
        User user = getCurrentUser(authentication);
        Cart cart = getUserCart(user);

        List<CartItemDto> items = getCartItemDto(cart);
        BigDecimal totalPrice = calculateTotalPrice(cart.getCartItems());

        CartDto cartDto = new CartDto();
        cartDto.setCartId(cart.getId());
        cartDto.setUserId(user.getId());
        cartDto.setTotalPrice(totalPrice);
        cartDto.setCartItems(items);
        return cartDto;
    }

    public Integer getNumberOfItemsInCart(Authentication authentication) {
        User user = getCurrentUser(authentication);
        Cart cart = getUserCart(user);
        return cart.getCartItems().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public CartDto addItemToCart(Integer productId, int quantity, Authentication authentication) {
        User user = getCurrentUser(authentication);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new AppException("Product not found", HttpStatus.NOT_FOUND));

        Cart cart = cartRepository.findCartByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setUpdatedAt(Instant.now());
                    return cartRepository.save(newCart);
                });

        Optional<CartItem> existingItemOpt = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        CartItem cartItem;
        if (existingItemOpt.isPresent()) {
            cartItem = existingItemOpt.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            cartItemRepository.save(cartItem);
        } else {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);

            CartItemId id = new CartItemId();
            id.setCartId(cart.getId());
            id.setProductId(product.getId());
            cartItem.setId(id);

            cart.getCartItems().add(cartItem);
        }

        List<CartItemDto> cartItemDtos = getCartItemDto(cart);
        BigDecimal totalPrice = calculateTotalPrice(cart.getCartItems());
        cartRepository.save(cart);

        CartDto cartDto = new CartDto();
        cartDto.setCartId(cart.getId());
        cartDto.setUserId(user.getId());
        cartDto.setTotalPrice(totalPrice);
        cartDto.setCartItems(cartItemDtos);

        return cartDto;
    }

    public CartDto removeItemFromCart(Integer productId, Authentication authentication) {
        User user = getCurrentUser(authentication);
        Cart cart = getUserCart(user);

        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new AppException("Cart item not found", HttpStatus.NOT_FOUND));

        cart.getCartItems().remove(cartItem);
        cartItemRepository.delete(cartItem);

        List<CartItemDto> cartItemDtos = getCartItemDto(cart);
        BigDecimal totalPrice = calculateTotalPrice(cart.getCartItems());

        CartDto cartDto = new CartDto();
        cartDto.setCartId(cart.getId());
        cartDto.setUserId(user.getId());
        cartDto.setTotalPrice(totalPrice);
        cartDto.setCartItems(cartItemDtos);
        return cartDto;
    }

    public CartDto updateQuantityItem(Integer productId, int quantity, Authentication authentication) {
        User user = getCurrentUser(authentication);
        Cart cart = getUserCart(user);

        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new AppException("Cart item not found", HttpStatus.NOT_FOUND));

        if (quantity <= 0) {
            cart.getCartItems().remove(cartItem);
            cartItemRepository.delete(cartItem);
        } else {
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }

        List<CartItemDto> cartItemDtos = getCartItemDto(cart);
        BigDecimal totalPrice = calculateTotalPrice(cart.getCartItems());

        CartDto cartDto = new CartDto();
        cartDto.setCartId(cart.getId());
        cartDto.setUserId(user.getId());
        cartDto.setTotalPrice(totalPrice);
        cartDto.setCartItems(cartItemDtos);
        return cartDto;
    }

}
