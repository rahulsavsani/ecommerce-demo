package com.ecommerce.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long>, JpaSpecificationExecutor<Order> {
    
    // Find orders by status (used in OrderStatusUpdateJob)
    List<Order> findByOrderStatus(EnumTypes.OrderStatus orderStatus);
}
