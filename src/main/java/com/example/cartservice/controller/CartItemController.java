package com.example.cartservice.controller;

import com.example.cartservice.model.dto.CartItemCreateUpdateDto;
import com.example.cartservice.model.dto.CartItemDto;
import com.example.cartservice.serice.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart-items")
@RequiredArgsConstructor
public class CartItemController {

    private final CartItemService cartItemService;

    @PostMapping("/{customerId}")
    public ResponseEntity<CartItemDto> addItem(
            @PathVariable Long customerId,
            @RequestBody CartItemCreateUpdateDto dto) {
        CartItemDto createdItem = cartItemService.addItem(customerId, dto);
        return ResponseEntity.ok(createdItem);
    }

    @DeleteMapping("/{customerId}/{productId}")
    public ResponseEntity<String> removeItem(
            @PathVariable Long customerId,
            @PathVariable Long productId) {
        cartItemService.removeItem(customerId, productId);
        return ResponseEntity.ok("Items deleted successfully");
    }
}

