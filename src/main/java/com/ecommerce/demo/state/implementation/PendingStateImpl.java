package com.ecommerce.demo.state.implementation;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.ecommerce.demo.EnumTypes.OrderStatus;
import com.ecommerce.demo.state.OrderState;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of OrderState for PENDING status.
 * 
 * <p>Defines behavior and transitions for orders in PENDING state:
 * <ul>
 *   <li>Can transition to: PROCESSING, CANCELLED</li>
 *   <li>Is cancellable: Yes</li>
 *   <li>Is modifiable: Yes</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Component
@RequiredArgsConstructor
public class PendingStateImpl implements OrderState {
    
    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return newStatus == OrderStatus.PROCESSING || 
               newStatus == OrderStatus.CANCELLED;
    }
    
    @Override
    public List<OrderStatus> getAllowedTransitions() {
        return Arrays.asList(OrderStatus.PROCESSING, OrderStatus.CANCELLED);
    }
    
    @Override
    public boolean isCancellable() {
        return true;
    }
    
    @Override
    public boolean isModifiable() {
        return true;
    }
    
    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PENDING;
    }
}
