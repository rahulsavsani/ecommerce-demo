package com.ecommerce.demo.specification;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.domain.Specification;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OrderSpecification Unit Tests")
class OrderSpecificationTest {

    @Test
    @DisplayName("Should create specification with customerId")
    void testHasCustomerId() {
        // When
        Specification<Order> spec = OrderSpecification.hasCustomerId(1L);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with null customerId")
    void testHasCustomerId_Null() {
        // When
        Specification<Order> spec = OrderSpecification.hasCustomerId(null);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with orderStatus")
    void testHasOrderStatus() {
        // When
        Specification<Order> spec = OrderSpecification.hasOrderStatus(EnumTypes.OrderStatus.PENDING);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with paymentStatus")
    void testHasPaymentStatus() {
        // When
        Specification<Order> spec = OrderSpecification.hasPaymentStatus(EnumTypes.PaymentStatus.PAID);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with paymentType")
    void testHasPaymentType() {
        // When
        Specification<Order> spec = OrderSpecification.hasPaymentType(EnumTypes.PaymentType.ADVANCE);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with deliverySpeed")
    void testHasDeliverySpeed() {
        // When
        Specification<Order> spec = OrderSpecification.hasDeliverySpeed(EnumTypes.DeliverySpeed.EXPRESS);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with minAmount")
    void testHasTotalAmountGreaterThan() {
        // When
        Specification<Order> spec = OrderSpecification.hasTotalAmountGreaterThan(100.0);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should create specification with maxAmount")
    void testHasTotalAmountLessThan() {
        // When
        Specification<Order> spec = OrderSpecification.hasTotalAmountLessThan(500.0);

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should build complete specification with all parameters")
    void testBuildSpecification_AllParameters() {
        // When
        Specification<Order> spec = OrderSpecification.buildSpecification(
                1L,
                EnumTypes.OrderStatus.PENDING,
                EnumTypes.PaymentStatus.PAID,
                EnumTypes.PaymentType.ADVANCE,
                EnumTypes.DeliverySpeed.REGULAR,
                50.0,
                200.0
        );

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should build specification with null parameters")
    void testBuildSpecification_NullParameters() {
        // When
        Specification<Order> spec = OrderSpecification.buildSpecification(
                null, null, null, null, null, null, null
        );

        // Then
        assertThat(spec).isNotNull();
    }

    @Test
    @DisplayName("Should build specification with partial parameters")
    void testBuildSpecification_PartialParameters() {
        // When
        Specification<Order> spec = OrderSpecification.buildSpecification(
                1L,
                EnumTypes.OrderStatus.PENDING,
                null,
                null,
                null,
                null,
                null
        );

        // Then
        assertThat(spec).isNotNull();
    }
}

