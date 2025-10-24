package com.ecommerce.demo.exception;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.dto.ErrorResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.WebRequest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("GlobalExceptionHandler Unit Tests")
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler exceptionHandler;

    @Mock
    private WebRequest webRequest;

    @BeforeEach
    void setUp() {
        when(webRequest.getDescription(false)).thenReturn("uri=/orders/1");
    }

    @Test
    @DisplayName("Should handle OrderNotFoundException")
    void testHandleOrderNotFoundException() {
        // Given
        OrderNotFoundException exception = new OrderNotFoundException(1L);

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleOrderNotFoundException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(404);
        assertThat(response.getBody().getError()).isEqualTo("Not Found");
        assertThat(response.getBody().getMessage()).contains("Order not found with ID: 1");
        assertThat(response.getBody().getPath()).isEqualTo("/orders/1");
    }

    @Test
    @DisplayName("Should handle InvalidPaymentConditionException")
    void testHandleInvalidPaymentConditionException() {
        // Given
        InvalidPaymentConditionException exception = new InvalidPaymentConditionException(
                EnumTypes.PaymentType.ADVANCE, 
                EnumTypes.PaymentStatus.FAILED
        );

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleInvalidPaymentConditionException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getError()).isEqualTo("Bad Request");
        assertThat(response.getBody().getMessage()).contains("Invalid payment combination");
    }

    @Test
    @DisplayName("Should handle OrderCancellationException")
    void testHandleOrderCancellationException() {
        // Given
        OrderCancellationException exception = new OrderCancellationException(1L);

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleOrderCancellationException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getMessage()).contains("cannot be cancelled");
    }

    @Test
    @DisplayName("Should handle InvalidOrderStateTransitionException")
    void testHandleInvalidOrderStateTransitionException() {
        // Given
        InvalidOrderStateTransitionException exception = new InvalidOrderStateTransitionException(
                EnumTypes.OrderStatus.DELIVERED,
                EnumTypes.OrderStatus.PENDING
        );

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleInvalidOrderStateTransitionException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getMessage()).contains("Invalid order state transition");
    }

    @Test
    @DisplayName("Should handle InvalidOrderDataException")
    void testHandleInvalidOrderDataException() {
        // Given
        InvalidOrderDataException exception = new InvalidOrderDataException("Order can't be null!");

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleInvalidOrderDataException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getMessage()).isEqualTo("Order can't be null!");
    }

    @Test
    @DisplayName("Should handle OrderProcessingException")
    void testHandleOrderProcessingException() {
        // Given
        OrderProcessingException exception = new OrderProcessingException("Processing failed");

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleOrderProcessingException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(500);
        assertThat(response.getBody().getError()).isEqualTo("Internal Server Error");
    }

    @Test
    @DisplayName("Should handle generic Exception")
    void testHandleGlobalException() {
        // Given
        Exception exception = new RuntimeException("Unexpected error");

        // When
        ResponseEntity<ErrorResponse> response = exceptionHandler
                .handleGlobalException(exception, webRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(500);
        assertThat(response.getBody().getMessage()).contains("unexpected error occurred");
    }
}

