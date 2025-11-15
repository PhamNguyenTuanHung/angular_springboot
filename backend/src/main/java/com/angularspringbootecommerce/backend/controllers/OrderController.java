package com.angularspringbootecommerce.backend.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {
//    private final OrderService orderService;
//    private final CartService cartService;
//    private final PaymentService paymentService;
//
//    @GetMapping("/{userId}")
//    public List<OrderDto> getOrdersByUserId(@PathVariable Long userId, Authentication authentication) {
//        return orderService.getOrdersByUserId(userId, authentication);
//    }
//
//    @PostMapping("/{userId}/checkout")
//    public ResponseEntity<PaymentDto> checkout(@PathVariable Long userId, Authentication authentication) throws StripeException {
//        CartDto cart = cartService.getCartByUserId(userId);
//        BigDecimal totalPrice = cart.getTotalPrice();
//        PaymentIntent paymentIntent = paymentService.createPaymentIntent(totalPrice);
//
//        Order createdOrder = orderService.createOrderFromCart(cart, userId, authentication);
//
//        cartService.clearCart(userId);
//
//        PaymentDto paymentDto = new PaymentDto(paymentIntent.getClientSecret(), totalPrice, "usd", createdOrder.getId());
//
//        return ResponseEntity.ok().body(paymentDto);
//    }
}
