package com.ecommerce.demo.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ErrorResponse Unit Tests")
class ErrorResponseTest {

    @Test
    @DisplayName("Should create ErrorResponse with all parameters")
    void testErrorResponse_AllParametersConstructor() {
        // Given
        LocalDateTime timestamp = LocalDateTime.now();

        // When
        ErrorResponse errorResponse = new ErrorResponse(
                timestamp,
                404,
                "Not Found",
                "Order not found",
                "/orders/1"
        );

        // Then
        assertThat(errorResponse.getTimestamp()).isEqualTo(timestamp);
        assertThat(errorResponse.getStatus()).isEqualTo(404);
        assertThat(errorResponse.getError()).isEqualTo("Not Found");
        assertThat(errorResponse.getMessage()).isEqualTo("Order not found");
        assertThat(errorResponse.getPath()).isEqualTo("/orders/1");
    }

    @Test
    @DisplayName("Should create ErrorResponse with three parameters")
    void testErrorResponse_ThreeParametersConstructor() {
        // When
        ErrorResponse errorResponse = new ErrorResponse(
                404,
                "Not Found",
                "Order not found"
        );

        // Then
        assertThat(errorResponse.getTimestamp()).isNotNull();
        assertThat(errorResponse.getStatus()).isEqualTo(404);
        assertThat(errorResponse.getError()).isEqualTo("Not Found");
        assertThat(errorResponse.getMessage()).isEqualTo("Order not found");
    }

    @Test
    @DisplayName("Should create ErrorResponse with no-args constructor")
    void testErrorResponse_NoArgsConstructor() {
        // When
        ErrorResponse errorResponse = new ErrorResponse();

        // Then
        assertThat(errorResponse).isNotNull();
    }

    @Test
    @DisplayName("Should set and get all fields")
    void testErrorResponse_SettersAndGetters() {
        // Given
        ErrorResponse errorResponse = new ErrorResponse();
        LocalDateTime timestamp = LocalDateTime.now();

        // When
        errorResponse.setTimestamp(timestamp);
        errorResponse.setStatus(400);
        errorResponse.setError("Bad Request");
        errorResponse.setMessage("Invalid input");
        errorResponse.setPath("/orders");

        // Then
        assertThat(errorResponse.getTimestamp()).isEqualTo(timestamp);
        assertThat(errorResponse.getStatus()).isEqualTo(400);
        assertThat(errorResponse.getError()).isEqualTo("Bad Request");
        assertThat(errorResponse.getMessage()).isEqualTo("Invalid input");
        assertThat(errorResponse.getPath()).isEqualTo("/orders");
    }
}

