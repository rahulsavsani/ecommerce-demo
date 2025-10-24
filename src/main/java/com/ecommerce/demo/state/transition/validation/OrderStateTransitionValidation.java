package com.ecommerce.demo.state.transition.validation;

import com.ecommerce.demo.EnumTypes.OrderStatus;
import com.ecommerce.demo.entity.Order;

/**
 * Interface for validating order state transitions.
 * 
 * <p>Implementations provide validation logic for specific transitions,
 * checking business rules and state constraints before allowing the transition.
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
public interface OrderStateTransitionValidation {
    
    void validateTransition(Order order, OrderStatus newOrderStatus);
}
