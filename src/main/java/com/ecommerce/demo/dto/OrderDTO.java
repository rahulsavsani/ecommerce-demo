package com.ecommerce.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.ecommerce.demo.EnumTypes;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderDTO {
    
    private Long id;
    private Long customerId;
    private LocalDateTime orderDate;
    private EnumTypes.OrderStatus orderStatus;
    private Double taxAmount;
    private Double couponDiscount;
    private Double totalAmount;
    private List<OrderItemDTO> orderItems;
    private EnumTypes.DeliverySpeed deliverySpeed;
    private Double deliveryFee;
    private LocalDateTime estimatedDeliveryDate;
    private EnumTypes.PaymentStatus paymentStatus;
    private EnumTypes.PaymentType paymentType;
}
