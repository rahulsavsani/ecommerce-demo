package com.ecommerce.demo.exception;

import com.ecommerce.demo.EnumTypes;

public class InvalidPaymentConditionException extends RuntimeException {
    
    public InvalidPaymentConditionException(String message) {
        super(message);
    }
    
    public InvalidPaymentConditionException(EnumTypes.PaymentType paymentType, EnumTypes.PaymentStatus paymentStatus) {
        super(String.format(
            "Invalid payment combination: PaymentType=%s, PaymentStatus=%s. " +
            "Valid combinations are: (ADVANCE + PAID) or (COD + any status)",
            paymentType, paymentStatus
        ));
    }
    
    public InvalidPaymentConditionException(String message, Throwable cause) {
        super(message, cause);
    }
}

