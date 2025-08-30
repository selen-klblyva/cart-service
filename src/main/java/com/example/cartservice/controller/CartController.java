package com.example.cartservice.controller;

import com.example.cartservice.model.dto.CartDto;
import com.example.cartservice.serice.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/{customerId}")
    public ResponseEntity<CartDto> getCartByCustomer(@PathVariable Long customerId) {
        CartDto cart = cartService.getCartByCustomer(customerId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/{customerId}")
    public ResponseEntity<CartDto> createCart(@PathVariable Long customerId) {
        CartDto cart = cartService.createCart(customerId);
        return ResponseEntity.status(201).body(cart);
    }
}
