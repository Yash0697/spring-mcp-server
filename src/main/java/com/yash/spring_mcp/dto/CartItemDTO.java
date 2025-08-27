package com.yash.spring_mcp.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemDTO {
    private String productName;
    private double price;
    private int quantity;
}
