package com.yash.spring_mcp.converter;

import com.yash.spring_mcp.document.CartItem;
import com.yash.spring_mcp.document.Product;
import com.yash.spring_mcp.dto.ProductDTO;

public class ProductEntityToDTOConverter {
    public static ProductDTO convert(Product product) {
        return ProductDTO.builder()
                .price(product.getPrice())
                .name(product.getName())
                .stock(product.getStock())
                .description(product.getDescription())
                .build();
    }
}
