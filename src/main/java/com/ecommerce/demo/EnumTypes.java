package com.ecommerce.demo;

public class EnumTypes {

    public enum OrderStatus {
        PENDING,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED,
        RETURNED,
        REPLACED,
        REFUNDED,
        EXCHANGED
    }

    public enum PaymentStatus {
        PAID,
        FAILED
    }

    public enum PaymentType {
        ADVANCE,
        COD
    }

    public enum DeliverySpeed {
        REGULAR,
        EXPRESS,
        ONE_DAY
    }
}

