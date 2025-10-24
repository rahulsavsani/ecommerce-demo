package com.ecommerce.demo.state.transition.validation.implementation;

import com.ecommerce.demo.state.implementation.PendingStateImpl;
import com.ecommerce.demo.exception.InvalidOrderStateTransitionException;
import org.springframework.beans.factory.annotation.Autowired;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.EnumTypes.OrderStatus;
import com.ecommerce.demo.state.transition.validation.OrderStateTransitionValidation;
import com.ecommerce.demo.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class PendingToProcessingTransitionValidationImpl implements OrderStateTransitionValidation {
   
    @Autowired
    private PendingStateImpl pendingStateImpl;
    
    @Override
    public void validateTransition(Order order, EnumTypes.OrderStatus newOrderStatus) {
        if (order.getOrderStatus().equals(OrderStatus.PENDING)
                && OrderStatus.PROCESSING.equals(newOrderStatus)
                && pendingStateImpl.canTransitionTo(newOrderStatus)) {
            return;
        }

        throw new InvalidOrderStateTransitionException(order.getOrderStatus(), newOrderStatus);
    }
}
