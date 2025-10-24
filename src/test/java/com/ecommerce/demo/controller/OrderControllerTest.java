package com.ecommerce.demo.controller;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.dto.OrderDTO;
import com.ecommerce.demo.dto.OrderItemDTO;
import com.ecommerce.demo.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@DisplayName("OrderController Unit Tests")
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    private OrderDTO testOrderDTO;

    @BeforeEach
    void setUp() {
        testOrderDTO = new OrderDTO();
        testOrderDTO.setId(1L);
        testOrderDTO.setCustomerId(1L);
        testOrderDTO.setOrderDate(LocalDateTime.now());
        testOrderDTO.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        testOrderDTO.setTotalAmount(100.0);
        testOrderDTO.setTaxAmount(10.0);
        testOrderDTO.setCouponDiscount(5.0);
        testOrderDTO.setDeliverySpeed(EnumTypes.DeliverySpeed.REGULAR);
        testOrderDTO.setDeliveryFee(5.0);
        testOrderDTO.setEstimatedDeliveryDate(LocalDateTime.now().plusDays(5));
        testOrderDTO.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        testOrderDTO.setPaymentStatus(EnumTypes.PaymentStatus.PAID);

        OrderItemDTO itemDTO = new OrderItemDTO();
        itemDTO.setId(1L);
        itemDTO.setOrderId(1L);
        itemDTO.setProductId(1L);
        itemDTO.setQuantity(2);
        itemDTO.setPrice(45.0);
        itemDTO.setSubtotal(90.0);
        testOrderDTO.setOrderItems(Arrays.asList(itemDTO));
    }

    @Test
    @DisplayName("Should create order successfully")
    void testCreateOrder_Success() throws Exception {
        // Given
        when(orderService.createOrder(any(OrderDTO.class)))
                .thenReturn(ResponseEntity.status(HttpStatus.CREATED).body(testOrderDTO));

        // When & Then
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testOrderDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerId").value(1))
                .andExpect(jsonPath("$.orderStatus").value("PENDING"))
                .andExpect(jsonPath("$.totalAmount").value(100.0));
    }

    @Test
    @DisplayName("Should return BAD_REQUEST for invalid payment")
    void testCreateOrder_InvalidPayment() throws Exception {
        // Given
        when(orderService.createOrder(any(OrderDTO.class)))
                .thenReturn(ResponseEntity.badRequest().build());

        // When & Then
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testOrderDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should get order by ID successfully")
    void testGetOrderById_Success() throws Exception {
        // Given
        when(orderService.getOrderById(1L))
                .thenReturn(ResponseEntity.ok(testOrderDTO));

        // When & Then
        mockMvc.perform(get("/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerId").value(1))
                .andExpect(jsonPath("$.orderStatus").value("PENDING"));
    }

    @Test
    @DisplayName("Should return NOT_FOUND when order doesn't exist")
    void testGetOrderById_NotFound() throws Exception {
        // Given
        when(orderService.getOrderById(999L))
                .thenReturn(ResponseEntity.notFound().build());

        // When & Then
        mockMvc.perform(get("/orders/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Should get orders by customer ID with filters")
    void testGetOrdersByCustomerId_Success() throws Exception {
        // Given
        List<OrderDTO> orders = Arrays.asList(testOrderDTO);
        Page<OrderDTO> orderPage = new PageImpl<>(orders);
        when(orderService.getOrdersWithFilters(
                anyLong(), any(), any(), any(), any(), any(), any(), anyInt(), anyInt()))
                .thenReturn(ResponseEntity.ok(orderPage));

        // When & Then
        mockMvc.perform(get("/orders/customer/1")
                        .param("orderStatus", "PENDING")
                        .param("paymentStatus", "PAID")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].id").value(1));
    }

    @Test
    @DisplayName("Should get orders with all filters")
    void testGetOrdersByCustomerId_WithAllFilters() throws Exception {
        // Given
        List<OrderDTO> orders = Arrays.asList(testOrderDTO);
        Page<OrderDTO> orderPage = new PageImpl<>(orders);
        when(orderService.getOrdersWithFilters(
                anyLong(), any(), any(), any(), any(), any(), any(), anyInt(), anyInt()))
                .thenReturn(ResponseEntity.ok(orderPage));

        // When & Then
        mockMvc.perform(get("/orders/customer/1")
                        .param("orderStatus", "PENDING")
                        .param("paymentStatus", "PAID")
                        .param("paymentType", "ADVANCE")
                        .param("deliverySpeed", "REGULAR")
                        .param("minAmount", "50.0")
                        .param("maxAmount", "150.0")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("Should get orders with default pagination")
    void testGetOrdersByCustomerId_DefaultPagination() throws Exception {
        // Given
        List<OrderDTO> orders = Arrays.asList(testOrderDTO);
        Page<OrderDTO> orderPage = new PageImpl<>(orders);
        when(orderService.getOrdersWithFilters(
                anyLong(), any(), any(), any(), any(), any(), any(), eq(0), eq(10)))
                .thenReturn(ResponseEntity.ok(orderPage));

        // When & Then
        mockMvc.perform(get("/orders/customer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("Should cancel order successfully")
    void testCancelOrder_Success() throws Exception {
        // Given
        when(orderService.cancelOrder(1L))
                .thenReturn(ResponseEntity.ok("Order has been cancelled successfully."));

        // When & Then
        mockMvc.perform(patch("/orders/cancel/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order has been cancelled successfully."));
    }

    @Test
    @DisplayName("Should return NOT_FOUND when cancelling non-existent order")
    void testCancelOrder_NotFound() throws Exception {
        // Given
        when(orderService.cancelOrder(999L))
                .thenReturn(ResponseEntity.notFound().build());

        // When & Then
        mockMvc.perform(patch("/orders/cancel/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Should return BAD_REQUEST when order cannot be cancelled")
    void testCancelOrder_BadRequest() throws Exception {
        // Given
        when(orderService.cancelOrder(1L))
                .thenReturn(ResponseEntity.badRequest().build());

        // When & Then
        mockMvc.perform(patch("/orders/cancel/1"))
                .andExpect(status().isBadRequest());
    }
}

