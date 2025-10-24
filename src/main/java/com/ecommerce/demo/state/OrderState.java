package com.ecommerce.demo.state;

import java.util.List;

import com.ecommerce.demo.EnumTypes.OrderStatus;

/**
 * Interface defining the contract for order state implementations.
 * 
 * <p>Part of the State pattern implementation for managing order lifecycle.
 * Each order status (PENDING, PROCESSING, etc.) has a corresponding state implementation.
 * 
 * <p>Responsibilities:
 * <ul>
 *   <li>Define valid state transitions</li>
 *   <li>Determine if order can be cancelled or modified</li>
 *   <li>Provide state-specific behavior</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
public interface OrderState {
    /**
     * Check if transition to new status is allowed
     */
    boolean canTransitionTo(OrderStatus newStatus);
    
    /**
     * Get list of valid next states
     */
    List<OrderStatus> getAllowedTransitions();
     
    /**
     * Check if order can be cancelled in this state
     */
    boolean isCancellable();
    
    /**
     * Check if order can be modified in this state
     */
    boolean isModifiable();
    
    /**
     * Get the current status
     */
    OrderStatus getStatus();
}