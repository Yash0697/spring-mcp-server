package com.yash.spring_mcp.converter;

import com.yash.spring_mcp.document.CartItem;
import com.yash.spring_mcp.dto.CartItemDTO;

public class CartItemEntityToDTOConverter {
    public static CartItemDTO convert(CartItem cartItem) {
        return CartItemDTO.builder()
                .price(cartItem.getPrice())
                .productName(cartItem.getProductName())
                .quantity(cartItem.getQuantity())
                .build();
    }
}
