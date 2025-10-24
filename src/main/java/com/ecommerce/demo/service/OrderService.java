package com.ecommerce.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.ecommerce.demo.state.transition.PendingToCancelledTransition;
import com.ecommerce.demo.exception.InvalidOrderDataException;
import com.ecommerce.demo.exception.InvalidOrderStateTransitionException;
import com.ecommerce.demo.exception.InvalidPaymentConditionException;
import com.ecommerce.demo.exception.OrderNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.dto.OrderDTO;
import com.ecommerce.demo.dto.OrderItemDTO;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.entity.OrderItem;
import com.ecommerce.demo.repository.OrderItemRepository;
import com.ecommerce.demo.repository.OrderRepository;
import com.ecommerce.demo.specification.OrderSpecification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service class for managing order business logic in the e-commerce system.
 * 
 * <p>This service handles all order-related operations including:
 * <ul>
 *   <li>Creating orders with payment validation</li>
 *   <li>Retrieving orders by ID or with complex filters</li>
 *   <li>Cancelling orders with state validation</li>
 *   <li>Converting between entities and DTOs</li>
 * </ul>
 * 
 * <p>Payment validation rules:
 * <ul>
 *   <li>ADVANCE payment type requires PAID payment status</li>
 *   <li>COD payment type accepts any payment status</li>
 * </ul>
 * 
 * <p>All methods return {@link ResponseEntity} objects for consistent HTTP response handling.
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    
    @Autowired
    private final OrderRepository orderRepository;

    @Autowired
    private final OrderItemRepository orderItemRepository;

    @Autowired
    private final PendingToCancelledTransition pendingToCancelledTransition;

    @Transactional
    public Order saveOrder(Order order) {
        if (order == null) {
            log.error("Order can't be null!");
            throw new InvalidOrderDataException("Order can't be null!");
        }
        return orderRepository.saveAndFlush(order);
    }
    
    @Transactional
    public ResponseEntity<OrderDTO> createOrder(OrderDTO orderDTO) {
        log.info("Creating order for customer ID: {}", orderDTO.getCustomerId());
        
        // Validate payment conditions (throws InvalidPaymentConditionException if invalid)
        validatePaymentConditions(orderDTO);
        
        // Create Order entity
        Order order = new Order();
        order.setCustomerId(orderDTO.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        order.setTaxAmount(orderDTO.getTaxAmount());
        order.setCouponDiscount(orderDTO.getCouponDiscount());
        order.setTotalAmount(orderDTO.getTotalAmount());
        order.setDeliverySpeed(orderDTO.getDeliverySpeed());
        order.setDeliveryFee(orderDTO.getDeliveryFee());
        order.setEstimatedDeliveryDate(orderDTO.getEstimatedDeliveryDate());
        order.setPaymentStatus(orderDTO.getPaymentStatus());
        order.setPaymentType(orderDTO.getPaymentType());
        
        // Save order
        Order savedOrder = orderRepository.saveAndFlush(order);
        log.info("Order saved with ID: {}", savedOrder.getId());
        
        // Create and save order items
        if (orderDTO.getOrderItems() != null && !orderDTO.getOrderItems().isEmpty()) {
            List<OrderItem> orderItems = orderDTO.getOrderItems().stream()
                    .map(itemDTO -> {
                        OrderItem orderItem = new OrderItem();
                        orderItem.setOrder(savedOrder);
                        orderItem.setProductId(itemDTO.getProductId());
                        orderItem.setQuantity(itemDTO.getQuantity());
                        orderItem.setPrice(itemDTO.getPrice());
                        orderItem.setSubtotal(itemDTO.getSubtotal());
                        return orderItem;
                    })
                    .collect(Collectors.toList());
            
            orderItemRepository.saveAllAndFlush(orderItems);
            log.info("Saved {} order items for order ID: {}", orderItems.size(), savedOrder.getId());
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedOrder));
    }
    
    public ResponseEntity<OrderDTO> getOrderById(Long orderId) {
        log.info("Fetching order with ID: {}", orderId);
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        return ResponseEntity.ok(convertToDTO(order));
    }
    
    public ResponseEntity<Page<OrderDTO>> getOrdersWithFilters(Long customerId, 
                                              EnumTypes.OrderStatus orderStatus,
                                              EnumTypes.PaymentStatus paymentStatus,
                                              EnumTypes.PaymentType paymentType,
                                              EnumTypes.DeliverySpeed deliverySpeed,
                                              Double minAmount,
                                              Double maxAmount,
                                              int page,
                                              int size) {
        log.info("Fetching orders with filters - customerId: {}, orderStatus: {}, page: {}, size: {}", 
                customerId, orderStatus, page, size);
        
        // Create specification for filtering
        Specification<Order> spec = OrderSpecification.buildSpecification(
                customerId, orderStatus, paymentStatus, paymentType, 
                deliverySpeed, minAmount, maxAmount);
        
        // Create pageable with sorting
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        
        // Execute query with pagination
        Page<Order> orderPage = orderRepository.findAll(spec, pageable);
        
        // Convert to DTO page
        return ResponseEntity.ok(orderPage.map(this::convertToDTO));
    }
    
    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setCustomerId(order.getCustomerId());
        dto.setOrderDate(order.getOrderDate());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setTaxAmount(order.getTaxAmount());
        dto.setCouponDiscount(order.getCouponDiscount());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setDeliverySpeed(order.getDeliverySpeed());
        dto.setDeliveryFee(order.getDeliveryFee());
        dto.setEstimatedDeliveryDate(order.getEstimatedDeliveryDate());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setPaymentType(order.getPaymentType());
        
        // Convert order items
        if (order.getOrderItems() != null) {
            List<OrderItemDTO> itemDTOs = order.getOrderItems().stream()
                    .map(this::convertItemToDTO)
                    .collect(Collectors.toList());
            dto.setOrderItems(itemDTOs);
        }
        
        return dto;
    }
    
    private OrderItemDTO convertItemToDTO(OrderItem orderItem) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(orderItem.getId());
        dto.setOrderId(orderItem.getOrder().getId());
        dto.setProductId(orderItem.getProductId());
        dto.setQuantity(orderItem.getQuantity());
        dto.setPrice(orderItem.getPrice());
        dto.setSubtotal(orderItem.getSubtotal());
        return dto;
    }
    
    private void validatePaymentConditions(OrderDTO orderDTO) {
        EnumTypes.PaymentType paymentType = orderDTO.getPaymentType();
        EnumTypes.PaymentStatus paymentStatus = orderDTO.getPaymentStatus();
        
        if (paymentType == null) {
            throw new InvalidPaymentConditionException("Payment type cannot be null");
        }
        
        if (paymentStatus == null) {
            throw new InvalidPaymentConditionException("Payment status cannot be null");
        }
        
        // Check payment conditions
        boolean isValidPayment = false;
        
        if (EnumTypes.PaymentType.ADVANCE.equals(paymentType) && 
            EnumTypes.PaymentStatus.PAID.equals(paymentStatus)) {
            isValidPayment = true;
            log.info("Valid ADVANCE payment with PAID status for order");
        } else if (EnumTypes.PaymentType.COD.equals(paymentType)) {
            isValidPayment = true;
            log.info("Valid COD payment type for order");
        }
        
        if (!isValidPayment) {
            log.error("Invalid payment combination: PaymentType={}, PaymentStatus={}", paymentType, paymentStatus);
            throw new InvalidPaymentConditionException(paymentType, paymentStatus);
        }
    }

    @Transactional
    public ResponseEntity<String> cancelOrder(Long orderId) {
        log.info("Attempting to cancel order with ID: {}", orderId);
        
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        
        pendingToCancelledTransition.transitionTo(order);
        log.info("Order with ID {} cancelled successfully", orderId);
        return ResponseEntity.ok("Order has been cancelled successfully.");
    }
}
