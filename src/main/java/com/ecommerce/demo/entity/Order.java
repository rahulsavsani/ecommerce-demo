package com.ecommerce.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.ecommerce.demo.EnumTypes;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "orders")
@Data
@RequiredArgsConstructor
@ToString(exclude = "orderItems")
@EqualsAndHashCode(exclude = "orderItems")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "customer_id", nullable = false)
    private Long customerId;
    
    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false)
    private EnumTypes.OrderStatus orderStatus;
    
    @Column(name = "tax_amount")
    private Double taxAmount;
    
    @Column(name = "coupon_discount")
    private Double couponDiscount;
    
    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_speed")
    private EnumTypes.DeliverySpeed deliverySpeed;
    
    @Column(name = "delivery_fee")
    private Double deliveryFee;
    
    @Column(name = "estimated_delivery_date")
    private LocalDateTime estimatedDeliveryDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private EnumTypes.PaymentStatus paymentStatus;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type")
    private EnumTypes.PaymentType paymentType;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
