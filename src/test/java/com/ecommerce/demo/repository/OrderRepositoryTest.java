package com.ecommerce.demo.repository;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@DisplayName("OrderRepository Unit Tests")
class OrderRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private OrderRepository orderRepository;

    private Order testOrder1;
    private Order testOrder2;

    @BeforeEach
    void setUp() {
        testOrder1 = new Order();
        testOrder1.setCustomerId(1L);
        testOrder1.setOrderDate(LocalDateTime.now());
        testOrder1.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        testOrder1.setTotalAmount(100.0);
        testOrder1.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        testOrder1.setPaymentStatus(EnumTypes.PaymentStatus.PAID);
        testOrder1.setCreatedAt(LocalDateTime.now());

        testOrder2 = new Order();
        testOrder2.setCustomerId(2L);
        testOrder2.setOrderDate(LocalDateTime.now());
        testOrder2.setOrderStatus(EnumTypes.OrderStatus.PROCESSING);
        testOrder2.setTotalAmount(200.0);
        testOrder2.setPaymentType(EnumTypes.PaymentType.COD);
        testOrder2.setPaymentStatus(EnumTypes.PaymentStatus.PAID);
        testOrder2.setCreatedAt(LocalDateTime.now());

        entityManager.persist(testOrder1);
        entityManager.persist(testOrder2);
        entityManager.flush();
    }

    @Test
    @DisplayName("Should find orders by status")
    void testFindByOrderStatus() {
        // When
        List<Order> pendingOrders = orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING);

        // Then
        assertThat(pendingOrders).hasSize(1);
        assertThat(pendingOrders.get(0).getCustomerId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("Should return empty list when no orders with status exist")
    void testFindByOrderStatus_NoResults() {
        // When
        List<Order> deliveredOrders = orderRepository.findByOrderStatus(EnumTypes.OrderStatus.DELIVERED);

        // Then
        assertThat(deliveredOrders).isEmpty();
    }

    @Test
    @DisplayName("Should save and retrieve order successfully")
    void testSaveAndRetrieve() {
        // Given
        Order newOrder = new Order();
        newOrder.setCustomerId(3L);
        newOrder.setOrderDate(LocalDateTime.now());
        newOrder.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        newOrder.setTotalAmount(150.0);
        newOrder.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        newOrder.setPaymentStatus(EnumTypes.PaymentStatus.PAID);
        newOrder.setCreatedAt(LocalDateTime.now());

        // When
        Order savedOrder = orderRepository.save(newOrder);
        Order foundOrder = orderRepository.findById(savedOrder.getId()).orElse(null);

        // Then
        assertThat(foundOrder).isNotNull();
        assertThat(foundOrder.getCustomerId()).isEqualTo(3L);
        assertThat(foundOrder.getTotalAmount()).isEqualTo(150.0);
    }

    @Test
    @DisplayName("Should update order successfully")
    void testUpdateOrder() {
        // Given
        Order order = orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING).get(0);
        order.setOrderStatus(EnumTypes.OrderStatus.PROCESSING);

        // When
        Order updatedOrder = orderRepository.save(order);

        // Then
        assertThat(updatedOrder.getOrderStatus()).isEqualTo(EnumTypes.OrderStatus.PROCESSING);
    }

    @Test
    @DisplayName("Should delete order successfully")
    void testDeleteOrder() {
        // Given
        Order order = orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING).get(0);
        Long orderId = order.getId();

        // When
        orderRepository.delete(order);
        orderRepository.flush();

        // Then
        assertThat(orderRepository.findById(orderId)).isEmpty();
    }
}

