package com.ecommerce.demo.state;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.state.implementation.PendingStateImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("PendingStateImpl Unit Tests")
class PendingStateImplTest {

    private PendingStateImpl pendingState;

    @BeforeEach
    void setUp() {
        pendingState = new PendingStateImpl();
    }

    @Test
    @DisplayName("Should allow transition to PROCESSING")
    void testCanTransitionTo_Processing() {
        // When
        boolean canTransition = pendingState.canTransitionTo(EnumTypes.OrderStatus.PROCESSING);

        // Then
        assertThat(canTransition).isTrue();
    }

    @Test
    @DisplayName("Should allow transition to CANCELLED")
    void testCanTransitionTo_Cancelled() {
        // When
        boolean canTransition = pendingState.canTransitionTo(EnumTypes.OrderStatus.CANCELLED);

        // Then
        assertThat(canTransition).isTrue();
    }

    @Test
    @DisplayName("Should not allow transition to SHIPPED")
    void testCanTransitionTo_Shipped() {
        // When
        boolean canTransition = pendingState.canTransitionTo(EnumTypes.OrderStatus.SHIPPED);

        // Then
        assertThat(canTransition).isFalse();
    }

    @Test
    @DisplayName("Should not allow transition to DELIVERED")
    void testCanTransitionTo_Delivered() {
        // When
        boolean canTransition = pendingState.canTransitionTo(EnumTypes.OrderStatus.DELIVERED);

        // Then
        assertThat(canTransition).isFalse();
    }

    @Test
    @DisplayName("Should return correct allowed transitions")
    void testGetAllowedTransitions() {
        // When
        List<EnumTypes.OrderStatus> allowedTransitions = pendingState.getAllowedTransitions();

        // Then
        assertThat(allowedTransitions).hasSize(2);
        assertThat(allowedTransitions).contains(
                EnumTypes.OrderStatus.PROCESSING,
                EnumTypes.OrderStatus.CANCELLED
        );
    }

    @Test
    @DisplayName("Should be cancellable")
    void testIsCancellable() {
        // When
        boolean isCancellable = pendingState.isCancellable();

        // Then
        assertThat(isCancellable).isTrue();
    }

    @Test
    @DisplayName("Should be modifiable")
    void testIsModifiable() {
        // When
        boolean isModifiable = pendingState.isModifiable();

        // Then
        assertThat(isModifiable).isTrue();
    }

    @Test
    @DisplayName("Should return PENDING status")
    void testGetStatus() {
        // When
        EnumTypes.OrderStatus status = pendingState.getStatus();

        // Then
        assertThat(status).isEqualTo(EnumTypes.OrderStatus.PENDING);
    }
}

