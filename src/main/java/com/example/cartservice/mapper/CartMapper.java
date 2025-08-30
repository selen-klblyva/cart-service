package com.example.cartservice.mapper;

import com.example.cartservice.dao.entity.CartEntity;
import com.example.cartservice.model.dto.CartDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CartItemMapper.class})
public interface CartMapper {

    CartDto toDto(CartEntity entity);

    CartEntity toEntity(CartDto dto);
}
