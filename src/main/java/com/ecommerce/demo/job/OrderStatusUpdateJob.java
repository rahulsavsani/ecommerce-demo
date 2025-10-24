package com.ecommerce.demo.job;

import java.util.List;

import com.ecommerce.demo.state.transition.PendingToProcessingTransition;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.demo.EnumTypes;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderStatusUpdateJob implements Job {
    
    private final OrderRepository orderRepository;
    
    private final PendingToProcessingTransition pendingToProcessingTransition;
    
    @Override
    @Transactional
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("Starting scheduled job to update PENDING orders to PROCESSING");
        
        try {
            // Find all PENDING orders
            List<Order> pendingOrders = orderRepository.findByOrderStatus(EnumTypes.OrderStatus.PENDING);
            
            log.info("Found {} PENDING orders to process", pendingOrders.size());
            
            int successCount = 0;
            int failureCount = 0;
            
            for (Order order : pendingOrders) {
                try {
                    pendingToProcessingTransition.transitionTo( order );
                    successCount++;
                    log.info("Successfully updated order ID: {} from PENDING to PROCESSING", order.getId());
                    
                } catch (Exception e) {
                    failureCount++;
                    log.error("Failed to update order ID: {} from PENDING to PROCESSING. Error: {}", 
                            order.getId(), e.getMessage());
                }
            }
            
            log.info("Order status update job completed. Success: {}, Failures: {}", successCount, failureCount);
            
        } catch (Exception e) {
            log.error("Error executing order status update job", e);
            throw new JobExecutionException("Failed to execute order status update job", e);
        }
    }
}
