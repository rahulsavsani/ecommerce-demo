package com.ecommerce.demo.state.implementation;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.ecommerce.demo.EnumTypes.OrderStatus;
import com.ecommerce.demo.state.OrderState;

@Component
@RequiredArgsConstructor
public class DeliveredStateImpl implements OrderState {

    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return newStatus == OrderStatus.RETURNED ||
               newStatus == OrderStatus.REPLACED ||
               newStatus == OrderStatus.EXCHANGED;
    }
    
    @Override
    public List<OrderStatus> getAllowedTransitions() {
        return Arrays.asList(OrderStatus.RETURNED, OrderStatus.EXCHANGED, OrderStatus.REPLACED);
    }
    
    @Override
    public boolean isCancellable() {
        return false;
    }
    
    @Override
    public boolean isModifiable() {
        return false;
    }
    
    @Override
    public OrderStatus getStatus() {
        return OrderStatus.DELIVERED;
    }
}


