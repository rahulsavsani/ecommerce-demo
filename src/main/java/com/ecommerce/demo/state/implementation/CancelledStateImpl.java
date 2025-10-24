package com.ecommerce.demo.state.implementation;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.ecommerce.demo.EnumTypes.OrderStatus;
import com.ecommerce.demo.state.OrderState;

@Component
@RequiredArgsConstructor
public class CancelledStateImpl implements OrderState {

    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return newStatus == OrderStatus.REFUNDED;
    }
    
    @Override
    public List<OrderStatus> getAllowedTransitions() {
        return Arrays.asList(OrderStatus.REFUNDED);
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
        return OrderStatus.CANCELLED;
    }
}


