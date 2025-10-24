package com.ecommerce.demo.state.transition;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;

/**
 * Interface for order state transition operations.
 * 
 * <p>Defines the contract for transitioning orders from one state to another.
 * Implementations handle specific transitions (e.g., PENDING → PROCESSING).
 * 
 * <p>Responsibilities:
 * <ul>
 *   <li>Validate transition is allowed</li>
 *   <li>Update order state</li>
 *   <li>Persist changes</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
public interface OrderStateTransition {

    void transitionTo( Order order );
}
