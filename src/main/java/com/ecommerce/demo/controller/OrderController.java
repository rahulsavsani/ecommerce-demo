package com.ecommerce.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.dto.OrderDTO;
import com.ecommerce.demo.service.OrderService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller for managing order operations in the e-commerce system.
 * 
 * <p>This controller provides endpoints for creating, retrieving, filtering, and cancelling orders.
 * All endpoints are mapped under the base path "/orders".
 * 
 * <p>Features:
 * <ul>
 *   <li>Create new orders with payment validation</li>
 *   <li>Retrieve orders by ID</li>
 *   <li>Filter orders by customer with multiple criteria (status, payment, delivery, amount)</li>
 *   <li>Cancel pending orders</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    
    /**
     * Service layer for order business logic operations.
     */
    @Autowired
    private final OrderService orderService;
    
    /**
     * Creates a new order in the system.
     * 
     * <p>Validates payment conditions before creating the order:
     * <ul>
     *   <li>ADVANCE payment requires PAID status</li>
     *   <li>COD payment accepts any status</li>
     * </ul>
     * 
     * @param orderDTO the order data transfer object containing order details
     * @return ResponseEntity with created order DTO and HTTP 201 status on success,
     *         HTTP 400 for invalid payment conditions, or HTTP 500 for server errors
     */
    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO orderDTO) {
        log.info("Received request to create order for customer ID: {}", orderDTO.getCustomerId());
        return orderService.createOrder(orderDTO);
    }
    
    /**
     * Retrieves an order by its unique identifier.
     * 
     * @param orderId the unique identifier of the order
     * @return ResponseEntity with order DTO and HTTP 200 status if found,
     *         or HTTP 404 if order doesn't exist
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long orderId) {
        log.info("Received request to get order by ID: {}", orderId);
        return orderService.getOrderById(orderId);
    }
    
    /**
     * Retrieves orders for a specific customer with optional filters and pagination.
     * 
     * <p>Supports filtering by:
     * <ul>
     *   <li>Order status (PENDING, PROCESSING, SHIPPED, etc.)</li>
     *   <li>Payment status (PAID, FAILED)</li>
     *   <li>Payment type (ADVANCE, COD)</li>
     *   <li>Delivery speed (REGULAR, EXPRESS, ONE_DAY)</li>
     *   <li>Amount range (minimum and maximum)</li>
     * </ul>
     * 
     * @param customerId the customer's unique identifier
     * @param orderStatus optional filter for order status
     * @param paymentStatus optional filter for payment status
     * @param paymentType optional filter for payment type
     * @param deliverySpeed optional filter for delivery speed
     * @param minAmount optional filter for minimum order amount
     * @param maxAmount optional filter for maximum order amount
     * @param page the page number (zero-based, default: 0)
     * @param size the page size (default: 10)
     * @return ResponseEntity with paginated list of orders matching the criteria
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByCustomerId(
            @PathVariable Long customerId,
            @RequestParam(required = false) EnumTypes.OrderStatus orderStatus,
            @RequestParam(required = false) EnumTypes.PaymentStatus paymentStatus,
            @RequestParam(required = false) EnumTypes.PaymentType paymentType,
            @RequestParam(required = false) EnumTypes.DeliverySpeed deliverySpeed,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Received request to get orders for customer ID: {}", customerId);
        return orderService.getOrdersWithFilters(
                customerId, orderStatus, paymentStatus, paymentType,
                deliverySpeed, minAmount, maxAmount, page, size);
    }

    /**
     * Cancels an existing order.
     * 
     * <p>Only orders in PENDING status can be cancelled. Orders in other states
     * (PROCESSING, SHIPPED, DELIVERED) cannot be cancelled.
     * 
     * @param orderId the unique identifier of the order to cancel
     * @return ResponseEntity with success message and HTTP 200 status if cancelled,
     *         HTTP 404 if order doesn't exist, or HTTP 400 if order cannot be cancelled
     */
    @PatchMapping("/cancel/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable Long orderId) {
        log.info("Received request to cancel order with ID: {}", orderId);
        return orderService.cancelOrder(orderId);
    }
    
}
