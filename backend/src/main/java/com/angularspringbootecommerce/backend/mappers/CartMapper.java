package com.angularspringbootecommerce.backend.mappers;

import com.angularspringbootecommerce.backend.dtos.CartDto;
import com.angularspringbootecommerce.backend.dtos.response.CartResponse;
import org.mapstruct.Mapper;



@Mapper(componentModel = "spring")
public interface CartMapper {
    CartResponse toCartResponse(CartDto cartDto);
}