package com.ecommerce.demo.repository;

import com.ecommerce.demo.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // All methods are inherited from JpaRepository (save, saveAll, etc.)
    // No custom methods are currently in use
}
