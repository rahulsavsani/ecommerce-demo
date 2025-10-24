package com.ecommerce.demo.exception;

import com.ecommerce.demo.EnumTypes.OrderStatus;

public class InvalidOrderStateTransitionException extends RuntimeException {
    
    public InvalidOrderStateTransitionException(OrderStatus currentStatus, OrderStatus newStatus) {
        super(String.format("Invalid order state transition from %s to %s", currentStatus, newStatus));
    }
    
    public InvalidOrderStateTransitionException(String message) {
        super(message);
    }
    
    public InvalidOrderStateTransitionException(String message, Throwable cause) {
        super(message, cause);
    }
}

