package com.ecommerce.demo.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;

import jakarta.persistence.criteria.Predicate;

public class OrderSpecification {
    
    public static Specification<Order> hasCustomerId(Long customerId) {
        return (root, query, criteriaBuilder) -> {
            if (customerId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("customerId"), customerId);
        };
    }
    
    public static Specification<Order> hasOrderStatus(EnumTypes.OrderStatus orderStatus) {
        return (root, query, criteriaBuilder) -> {
            if (orderStatus == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("orderStatus"), orderStatus);
        };
    }
    
    public static Specification<Order> hasPaymentStatus(EnumTypes.PaymentStatus paymentStatus) {
        return (root, query, criteriaBuilder) -> {
            if (paymentStatus == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("paymentStatus"), paymentStatus);
        };
    }
    
    public static Specification<Order> hasPaymentType(EnumTypes.PaymentType paymentType) {
        return (root, query, criteriaBuilder) -> {
            if (paymentType == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("paymentType"), paymentType);
        };
    }
    
    public static Specification<Order> hasDeliverySpeed(EnumTypes.DeliverySpeed deliverySpeed) {
        return (root, query, criteriaBuilder) -> {
            if (deliverySpeed == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("deliverySpeed"), deliverySpeed);
        };
    }
    
    public static Specification<Order> hasTotalAmountGreaterThan(Double minAmount) {
        return (root, query, criteriaBuilder) -> {
            if (minAmount == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.greaterThanOrEqualTo(root.get("totalAmount"), minAmount);
        };
    }
    
    public static Specification<Order> hasTotalAmountLessThan(Double maxAmount) {
        return (root, query, criteriaBuilder) -> {
            if (maxAmount == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.lessThanOrEqualTo(root.get("totalAmount"), maxAmount);
        };
    }
    
    public static Specification<Order> buildSpecification(Long customerId, 
                                                        EnumTypes.OrderStatus orderStatus,
                                                        EnumTypes.PaymentStatus paymentStatus,
                                                        EnumTypes.PaymentType paymentType,
                                                        EnumTypes.DeliverySpeed deliverySpeed,
                                                        Double minAmount,
                                                        Double maxAmount) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            predicates.add(hasCustomerId(customerId).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasOrderStatus(orderStatus).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasPaymentStatus(paymentStatus).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasPaymentType(paymentType).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasDeliverySpeed(deliverySpeed).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasTotalAmountGreaterThan(minAmount).toPredicate(root, query, criteriaBuilder));
            predicates.add(hasTotalAmountLessThan(maxAmount).toPredicate(root, query, criteriaBuilder));
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
