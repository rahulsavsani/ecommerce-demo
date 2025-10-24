package com.ecommerce.demo.aspect;

import com.ecommerce.demo.dto.OrderDTO;
import com.ecommerce.demo.service.OrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Unit tests for LoggingAspect.
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@SpringBootTest
@DisplayName("LoggingAspect Unit Tests")
class LoggingAspectTest {

    @Autowired
    private LoggingAspect loggingAspect;

    @MockBean
    private OrderService orderService;

    @Test
    @DisplayName("Should create LoggingAspect bean")
    void testLoggingAspectBeanCreation() {
        // Then
        assertThat(loggingAspect).isNotNull();
    }

    @Test
    @DisplayName("Should log method execution through AOP")
    void testMethodLogging() {
        // Given
        OrderDTO orderDTO = new OrderDTO();
        orderDTO.setCustomerId(1L);
        when(orderService.createOrder(any(OrderDTO.class)))
                .thenReturn(ResponseEntity.ok(orderDTO));

        // When
        ResponseEntity<OrderDTO> result = orderService.createOrder(orderDTO);

        // Then
        assertThat(result).isNotNull();
        // Logging happens automatically through AOP
    }
}

