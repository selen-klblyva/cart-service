package com.example.cartservice.mapper;

import com.example.cartservice.dao.entity.CartItemEntity;
import com.example.cartservice.model.dto.CartItemCreateUpdateDto;
import com.example.cartservice.model.dto.CartItemDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    CartItemDto toDto(CartItemEntity entity);

    CartItemEntity toEntity(CartItemDto dto);

    CartItemEntity toEntity(CartItemCreateUpdateDto dto);
}

