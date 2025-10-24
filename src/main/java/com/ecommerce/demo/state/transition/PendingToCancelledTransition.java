package com.ecommerce.demo.state.transition;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.state.transition.validation.implementation.PendingToCancelledTransitionValidationImpl;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Handles the transition of orders from PENDING to CANCELLED state.
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class PendingToCancelledTransition implements OrderStateTransition {

    private final PendingToCancelledTransitionValidationImpl pendingToCancelledTransitionValidation;
    private final OrderRepository orderRepository;

    @Override
    public void transitionTo(Order order) {
        if (order == null) {
            log.error("Cannot transition null order to CANCELLED state");
            throw new IllegalArgumentException("Order cannot be null");
        }

        log.info("Attempting to transition order ID {} from {} to CANCELLED", 
                order.getId(), order.getOrderStatus());
        
        // Validate the transition (throws InvalidOrderStateTransitionException if invalid)
        pendingToCancelledTransitionValidation.validateTransition(order, EnumTypes.OrderStatus.CANCELLED);
        
        // Perform the transition
        order.setOrderStatus(EnumTypes.OrderStatus.CANCELLED);
        orderRepository.saveAndFlush(order);
        
        log.info("Successfully transitioned order ID {} to CANCELLED state", order.getId());
    }
}
