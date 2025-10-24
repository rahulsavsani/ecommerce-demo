package com.ecommerce.demo.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderItemDTO {
    
    private Long id;
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private Double price;
    private Double subtotal;
}
