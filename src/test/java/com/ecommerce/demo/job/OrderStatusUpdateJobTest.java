package com.ecommerce.demo.job;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("OrderStatusUpdateJob Unit Tests")
class OrderStatusUpdateJobTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private JobExecutionContext jobContext;

    @InjectMocks
    private OrderStatusUpdateJob orderStatusUpdateJob;

    private Order pendingOrder1;
    private Order pendingOrder2;

    @BeforeEach
    void setUp() {
        pendingOrder1 = new Order();
        pendingOrder1.setId(1L);
        pendingOrder1.setCustomerId(1L);
        pendingOrder1.setOrderDate(LocalDateTime.now());
        pendingOrder1.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        pendingOrder1.setTotalAmount(100.0);
        pendingOrder1.setPaymentType(EnumTypes.PaymentType.ADVANCE);
        pendingOrder1.setPaymentStatus(EnumTypes.PaymentStatus.PAID);

        pendingOrder2 = new Order();
        pendingOrder2.setId(2L);
        pendingOrder2.setCustomerId(2L);
        pendingOrder2.setOrderDate(LocalDateTime.now());
        pendingOrder2.setOrderStatus(EnumTypes.OrderStatus.PENDING);
        pendingOrder2.setTotalAmount(200.0);
        pendingOrder2.setPaymentType(EnumTypes.PaymentType.COD);
        pendingOrder2.setPaymentStatus(EnumTypes.PaymentStatus.PAID);
    }

    @Test
    @DisplayName("Should execute job successfully when no pending orders exist")
    void testExecute_NoPendingOrders() throws JobExecutionException {
        // Given
        when(orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING))
                .thenReturn(Collections.emptyList());

        // When
        orderStatusUpdateJob.execute(jobContext);

        // Then
        verify(orderRepository, times(1)).findByOrderStatus(EnumTypes.OrderStatus.PENDING);
    }

    @Test
    @DisplayName("Should throw JobExecutionException when repository throws exception")
    void testExecute_RepositoryException() {
        // Given
        when(orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING))
                .thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThatThrownBy(() -> orderStatusUpdateJob.execute(jobContext))
                .isInstanceOf(JobExecutionException.class)
                .hasMessageContaining("Failed to execute order status update job");

        verify(orderRepository, times(1)).findByOrderStatus(EnumTypes.OrderStatus.PENDING);
    }
}

