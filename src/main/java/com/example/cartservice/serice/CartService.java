package com.example.cartservice.serice;

import com.example.cartservice.dao.entity.CartEntity;
import com.example.cartservice.dao.repository.CartRepository;
import com.example.cartservice.exception.CartNotFoundException;
import com.example.cartservice.mapper.CartMapper;
import com.example.cartservice.model.dto.CartDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;

    public CartDto getCartByCustomer(Long customerId) {
        CartEntity cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new CartNotFoundException("Cart not found"));
        return cartMapper.toDto(cart);
    }

    public CartDto createCart(Long customerId) {
        CartEntity cart = CartEntity.builder()
                .customerId(customerId)
                .items(new ArrayList<>())
                .build();
        CartEntity saved = cartRepository.save(cart);
        return cartMapper.toDto(saved);
    }
}

