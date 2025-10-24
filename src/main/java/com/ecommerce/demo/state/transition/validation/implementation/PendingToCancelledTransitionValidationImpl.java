package com.ecommerce.demo.state.transition.validation.implementation;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.state.implementation.PendingStateImpl;
import com.ecommerce.demo.state.transition.validation.OrderStateTransitionValidation;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.exception.InvalidOrderStateTransitionException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Validates the transition from PENDING to CANCELLED state.
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class PendingToCancelledTransitionValidationImpl implements OrderStateTransitionValidation {

    private final PendingStateImpl pendingStateImpl;

    @Override
    public void validateTransition(Order order, EnumTypes.OrderStatus newOrderStatus) {
        log.debug("Validating transition for order ID {} from {} to {}", 
                order.getId(), order.getOrderStatus(), newOrderStatus);
        
        if (EnumTypes.OrderStatus.PENDING.equals(order.getOrderStatus())
                && EnumTypes.OrderStatus.CANCELLED.equals(newOrderStatus)
                && pendingStateImpl.canTransitionTo(newOrderStatus)) {
            log.debug("Transition validation successful");
            return;
        }

        log.error("Invalid transition for order ID {} from {} to {}", 
                order.getId(), order.getOrderStatus(), newOrderStatus);
        throw new InvalidOrderStateTransitionException(order.getOrderStatus(), newOrderStatus);
    }
}
