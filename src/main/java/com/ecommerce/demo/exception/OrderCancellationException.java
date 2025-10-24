package com.ecommerce.demo.exception;

public class OrderCancellationException extends RuntimeException {
    
    public OrderCancellationException(Long orderId) {
        super("Order with ID " + orderId + " cannot be cancelled");
    }
    
    public OrderCancellationException(String message) {
        super(message);
    }
    
    public OrderCancellationException(String message, Throwable cause) {
        super(message, cause);
    }
}

