package com.example.cartservice.serice;

import com.example.cartservice.dao.entity.CartEntity;
import com.example.cartservice.dao.entity.CartItemEntity;
import com.example.cartservice.dao.repository.CartItemRepository;
import com.example.cartservice.dao.repository.CartRepository;
import com.example.cartservice.mapper.CartItemMapper;
import com.example.cartservice.model.dto.CartItemCreateUpdateDto;
import com.example.cartservice.model.dto.CartItemDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final CartItemMapper cartItemMapper;

    public CartItemDto addItem(Long customerId, CartItemCreateUpdateDto dto) {
        CartEntity cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItemEntity item = cartItemMapper.toEntity(dto);
        item.setCartEntity(cart);
        CartItemEntity saved = cartItemRepository.save(item);
        return cartItemMapper.toDto(saved);
    }

    public void removeItem(Long customerId, Long productId) {
        CartEntity cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItemEntity item = cart.getItems().stream()
                .filter(ci -> ci.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found in cart"));

        cartItemRepository.delete(item);
    }
}
