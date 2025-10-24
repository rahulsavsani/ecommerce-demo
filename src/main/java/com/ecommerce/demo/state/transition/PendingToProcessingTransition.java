package com.ecommerce.demo.state.transition;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.state.transition.validation.implementation.PendingToProcessingTransitionValidationImpl;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PendingToProcessingTransition implements OrderStateTransition {

    @Autowired
    private PendingToProcessingTransitionValidationImpl pendingToProcessingTransitionValidation;
    // Other validator implementations can be added here

    @Autowired
    private OrderService orderService;

    @Override
    public void transitionTo( Order order ) {

        if ( order != null ) {

            try {
                pendingToProcessingTransitionValidation.validateTransition( order, EnumTypes.OrderStatus.PROCESSING );
                order.setOrderStatus( EnumTypes.OrderStatus.PROCESSING );
                orderService.saveOrder( order );
            }
            catch ( Exception e ) {
                log.error("Order can't be transitioned to PROCESSING state : " + e);
            }
        }
    }
}
