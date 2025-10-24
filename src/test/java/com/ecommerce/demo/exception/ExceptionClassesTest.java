package com.ecommerce.demo.exception;

import com.ecommerce.demo.EnumTypes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Exception Classes Unit Tests")
class ExceptionClassesTest {

    @Test
    @DisplayName("OrderNotFoundException - with order ID")
    void testOrderNotFoundException_WithOrderId() {
        // When
        OrderNotFoundException exception = new OrderNotFoundException(1L);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Order not found with ID: 1");
    }

    @Test
    @DisplayName("OrderNotFoundException - with custom message")
    void testOrderNotFoundException_WithMessage() {
        // When
        OrderNotFoundException exception = new OrderNotFoundException("Custom message");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Custom message");
    }

    @Test
    @DisplayName("OrderNotFoundException - with message and cause")
    void testOrderNotFoundException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        OrderNotFoundException exception = new OrderNotFoundException("Custom message", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Custom message");
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("InvalidPaymentConditionException - with message")
    void testInvalidPaymentConditionException_WithMessage() {
        // When
        InvalidPaymentConditionException exception = new InvalidPaymentConditionException("Invalid payment");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid payment");
    }

    @Test
    @DisplayName("InvalidPaymentConditionException - with payment types")
    void testInvalidPaymentConditionException_WithPaymentTypes() {
        // When
        InvalidPaymentConditionException exception = new InvalidPaymentConditionException(
                EnumTypes.PaymentType.ADVANCE,
                EnumTypes.PaymentStatus.FAILED
        );

        // Then
        assertThat(exception.getMessage())
                .contains("Invalid payment combination")
                .contains("ADVANCE")
                .contains("FAILED");
    }

    @Test
    @DisplayName("InvalidPaymentConditionException - with message and cause")
    void testInvalidPaymentConditionException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        InvalidPaymentConditionException exception = new InvalidPaymentConditionException("Invalid payment", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid payment");
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("OrderCancellationException - with order ID")
    void testOrderCancellationException_WithOrderId() {
        // When
        OrderCancellationException exception = new OrderCancellationException(1L);

        // Then
        assertThat(exception.getMessage()).contains("Order with ID 1 cannot be cancelled");
    }

    @Test
    @DisplayName("OrderCancellationException - with message")
    void testOrderCancellationException_WithMessage() {
        // When
        OrderCancellationException exception = new OrderCancellationException("Cannot cancel");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Cannot cancel");
    }

    @Test
    @DisplayName("OrderCancellationException - with message and cause")
    void testOrderCancellationException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        OrderCancellationException exception = new OrderCancellationException("Cannot cancel", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Cannot cancel");
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("InvalidOrderStateTransitionException - with states")
    void testInvalidOrderStateTransitionException_WithStates() {
        // When
        InvalidOrderStateTransitionException exception = new InvalidOrderStateTransitionException(
                EnumTypes.OrderStatus.DELIVERED,
                EnumTypes.OrderStatus.PENDING
        );

        // Then
        assertThat(exception.getMessage())
                .contains("Invalid order state transition")
                .contains("DELIVERED")
                .contains("PENDING");
    }

    @Test
    @DisplayName("InvalidOrderStateTransitionException - with message")
    void testInvalidOrderStateTransitionException_WithMessage() {
        // When
        InvalidOrderStateTransitionException exception = new InvalidOrderStateTransitionException("Invalid transition");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid transition");
    }

    @Test
    @DisplayName("InvalidOrderStateTransitionException - with message and cause")
    void testInvalidOrderStateTransitionException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        InvalidOrderStateTransitionException exception = new InvalidOrderStateTransitionException("Invalid transition", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid transition");
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("OrderProcessingException - with message")
    void testOrderProcessingException_WithMessage() {
        // When
        OrderProcessingException exception = new OrderProcessingException("Processing failed");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Processing failed");
    }

    @Test
    @DisplayName("OrderProcessingException - with message and cause")
    void testOrderProcessingException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        OrderProcessingException exception = new OrderProcessingException("Processing failed", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Processing failed");
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("InvalidOrderDataException - with message")
    void testInvalidOrderDataException_WithMessage() {
        // When
        InvalidOrderDataException exception = new InvalidOrderDataException("Invalid data");

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid data");
    }

    @Test
    @DisplayName("InvalidOrderDataException - with message and cause")
    void testInvalidOrderDataException_WithMessageAndCause() {
        // Given
        Throwable cause = new RuntimeException("Root cause");

        // When
        InvalidOrderDataException exception = new InvalidOrderDataException("Invalid data", cause);

        // Then
        assertThat(exception.getMessage()).isEqualTo("Invalid data");
        assertThat(exception.getCause()).isEqualTo(cause);
    }
}

