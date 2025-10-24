package com.ecommerce.demo.service;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.dto.OrderDTO;
import com.ecommerce.demo.dto.OrderItemDTO;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.entity.OrderItem;
import com.ecommerce.demo.exception.InvalidOrderDataException;
import com.ecommerce.demo.exception.InvalidPaymentConditionException;
import com.ecommerce.demo.exception.OrderNotFoundException;
import com.ecommerce.demo.repository.OrderItemRepository;
import com.ecommerce.demo.repository.OrderRepository;
import com.ecommerce.demo.specification.OrderSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("OrderService Unit Tests")
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private OrderService orderService;

    private OrderDTO testOrderDTO;
    private Order testOrder;
    private List<OrderItemDTO> orderItemDTOs;
    private List<OrderItem> orderItems;

    @BeforeEach
    void setUp() {
        // Setup test data
        testOrderDTO = new OrderDTO();
        testOrderDTO.setCustomerId(1L);
        testOrderDTO.setTotalAmount(100.0);
        testOrderDTO.setTaxAmount(10.0);
        testOrderDTO.setCouponDiscount(5.0);
        testOrderDTO.setDeliverySpeed(EnumTypes.DeliverySpeed.REGULAR);
        testOrderDTO.setDeliveryFee(5.0);
        testOrderDTO.setEstimatedDeliveryDate(LocalDateTime.now().plusDays(5));
        testOrderDTO.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        testOrderDTO.setPaymentStatus(EnumTypes.PaymentStatus.PAID);

        // Setup order items
        OrderItemDTO itemDTO = new OrderItemDTO();
        itemDTO.setProductId(1L);
        itemDTO.setQuantity(2);
        itemDTO.setPrice(45.0);
        itemDTO.setSubtotal(90.0);
        orderItemDTOs = Arrays.asList(itemDTO);
        testOrderDTO.setOrderItems(orderItemDTOs);

        // Setup entity
        testOrder = new Order();
        testOrder.setId(1L);
        testOrder.setCustomerId(1L);
        testOrder.setOrderDate(LocalDateTime.now());
        testOrder.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        testOrder.setTotalAmount(100.0);
        testOrder.setTaxAmount(10.0);
        testOrder.setCouponDiscount(5.0);
        testOrder.setDeliverySpeed(EnumTypes.DeliverySpeed.REGULAR);
        testOrder.setDeliveryFee(5.0);
        testOrder.setEstimatedDeliveryDate(LocalDateTime.now().plusDays(5));
        testOrder.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        testOrder.setPaymentStatus(EnumTypes.PaymentStatus.PAID);

        // Setup order items entity
        OrderItem item = new OrderItem();
        item.setId(1L);
        item.setOrder(testOrder);
        item.setProductId(1L);
        item.setQuantity(2);
        item.setPrice(45.0);
        item.setSubtotal(90.0);
        orderItems = Arrays.asList(item);
        testOrder.setOrderItems(orderItems);
    }

    @Test
    @DisplayName("Should save order successfully")
    void testSaveOrder_Success() {
        // Given
        when(orderRepository.saveAndFlush(any(Order.class))).thenReturn(testOrder);

        // When
        Order savedOrder = orderService.saveOrder(testOrder);

        // Then
        assertThat(savedOrder).isNotNull();
        assertThat(savedOrder.getId()).isEqualTo(1L);
        verify(orderRepository, times(1)).saveAndFlush(testOrder);
    }

    @Test
    @DisplayName("Should throw InvalidOrderDataException when order is null")
    void testSaveOrder_NullOrder() {
        // When & Then
        assertThatThrownBy(() -> orderService.saveOrder(null))
                .isInstanceOf(InvalidOrderDataException.class)
                .hasMessage("Order can't be null!");

        verify(orderRepository, never()).saveAndFlush(any());
    }

    @Test
    @DisplayName("Should create order successfully with ADVANCE payment and PAID status")
    void testCreateOrder_Success_AdvancePaid() {
        // Given
        when(orderRepository.saveAndFlush(any(Order.class))).thenReturn(testOrder);
        when(orderItemRepository.saveAllAndFlush(anyList())).thenReturn(orderItems);

        // When
        ResponseEntity<OrderDTO> response = orderService.createOrder(testOrderDTO);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCustomerId()).isEqualTo(1L);
        verify(orderRepository, times(1)).saveAndFlush(any(Order.class));
        verify(orderItemRepository, times(1)).saveAllAndFlush(anyList());
    }

    @Test
    @DisplayName("Should create order successfully with COD payment")
    void testCreateOrder_Success_COD() {
        // Given
        testOrderDTO.setPaymentType(EnumTypes.PaymentType.COD);
        testOrder.setPaymentType(EnumTypes.PaymentType.COD);
        // Don't set payment status - COD accepts any status
        when(orderRepository.saveAndFlush(any(Order.class))).thenReturn(testOrder);
        when(orderItemRepository.saveAllAndFlush(anyList())).thenReturn(orderItems);

        // When
        ResponseEntity<OrderDTO> response = orderService.createOrder(testOrderDTO);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getPaymentType()).isEqualTo(EnumTypes.PaymentType.COD);
        verify(orderRepository, times(1)).saveAndFlush(any(Order.class));
        verify(orderItemRepository, times(1)).saveAllAndFlush(anyList());
    }

    @Test
    @DisplayName("Should create order without items")
    void testCreateOrder_Success_NoItems() {
        // Given
        testOrderDTO.setOrderItems(null);
        when(orderRepository.saveAndFlush(any(Order.class))).thenReturn(testOrder);

        // When
        ResponseEntity<OrderDTO> response = orderService.createOrder(testOrderDTO);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        verify(orderRepository, times(1)).saveAndFlush(any(Order.class));
        verify(orderItemRepository, never()).saveAllAndFlush(anyList());
    }

    @Test
    @DisplayName("Should throw InvalidPaymentConditionException when payment type is null")
    void testCreateOrder_NullPaymentType() {
        // Given
        testOrderDTO.setPaymentType(null);

        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(testOrderDTO))
                .isInstanceOf(InvalidPaymentConditionException.class)
                .hasMessage("Payment type cannot be null");
        
        verify(orderRepository, never()).saveAndFlush(any());
    }

    @Test
    @DisplayName("Should throw InvalidPaymentConditionException when payment status is null")
    void testCreateOrder_NullPaymentStatus() {
        // Given
        testOrderDTO.setPaymentStatus(null);

        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(testOrderDTO))
                .isInstanceOf(InvalidPaymentConditionException.class)
                .hasMessage("Payment status cannot be null");
        
        verify(orderRepository, never()).saveAndFlush(any());
    }

    @Test
    @DisplayName("Should throw InvalidPaymentConditionException for invalid payment combination (ADVANCE + FAILED)")
    void testCreateOrder_InvalidPaymentCombination() {
        // Given
        testOrderDTO.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        testOrderDTO.setPaymentStatus(EnumTypes.PaymentStatus.FAILED);

        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(testOrderDTO))
                .isInstanceOf(InvalidPaymentConditionException.class)
                .hasMessageContaining("Invalid payment combination");
        
        verify(orderRepository, never()).saveAndFlush(any());
    }

    @Test
    @DisplayName("Should propagate RuntimeException when repository throws exception")
    void testCreateOrder_RepositoryException() {
        // Given
        when(orderRepository.saveAndFlush(any(Order.class)))
                .thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThatThrownBy(() -> orderService.createOrder(testOrderDTO))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Database error");
    }

    @Test
    @DisplayName("Should get order by ID successfully")
    void testGetOrderById_Success() {
        // Given
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        // When
        ResponseEntity<OrderDTO> response = orderService.getOrderById(1L);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCustomerId()).isEqualTo(1L);
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw OrderNotFoundException when order doesn't exist")
    void testGetOrderById_NotFound() {
        // Given
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> orderService.getOrderById(999L))
                .isInstanceOf(OrderNotFoundException.class)
                .hasMessageContaining("Order not found with ID: 999");
        
        verify(orderRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Should propagate RuntimeException when findById throws exception")
    void testGetOrderById_Exception() {
        // Given
        when(orderRepository.findById(1L)).thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThatThrownBy(() -> orderService.getOrderById(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Database error");
    }

    @Test
    @DisplayName("Should get orders with filters successfully")
    void testGetOrdersWithFilters_Success() {
        // Given
        List<Order> orders = Arrays.asList(testOrder);
        Page<Order> orderPage = new PageImpl<>(orders);
        when(orderRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(orderPage);

        // When
        ResponseEntity<Page<OrderDTO>> response = orderService.getOrdersWithFilters(
                1L, 
                EnumTypes.OrderStatus.PENDING,
                EnumTypes.PaymentStatus.PAID,
                EnumTypes.PaymentType.ADVANCE,
                EnumTypes.DeliverySpeed.REGULAR,
                50.0, 
                150.0, 
                0, 
                10
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getContent()).hasSize(1);
        verify(orderRepository, times(1)).findAll(any(Specification.class), any(Pageable.class));
    }

    @Test
    @DisplayName("Should propagate RuntimeException when filters query throws exception")
    void testGetOrdersWithFilters_Exception() {
        // Given
        when(orderRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThatThrownBy(() -> orderService.getOrdersWithFilters(
                1L, null, null, null, null, null, null, 0, 10
        ))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Database error");
    }

    @Test
    @DisplayName("Should return empty page when no orders match filters")
    void testGetOrdersWithFilters_EmptyResult() {
        // Given
        Page<Order> emptyPage = new PageImpl<>(new ArrayList<>());
        when(orderRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(emptyPage);

        // When
        ResponseEntity<Page<OrderDTO>> response = orderService.getOrdersWithFilters(
                1L, null, null, null, null, null, null, 0, 10
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getContent()).isEmpty();
    }
}

