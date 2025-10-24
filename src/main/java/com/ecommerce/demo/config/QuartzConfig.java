package com.ecommerce.demo.config;

import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.scheduling.quartz.SpringBeanJobFactory;

import com.ecommerce.demo.job.OrderStatusUpdateJob;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class QuartzConfig {
    
    private final ApplicationContext applicationContext;
    
    @Bean
    public JobDetail orderStatusUpdateJobDetail() {
        return JobBuilder.newJob(OrderStatusUpdateJob.class)
                .withIdentity("orderStatusUpdateJob", "orderJobs")
                .withDescription("Job to update PENDING orders to PROCESSING")
                .storeDurably()
                .build();
    }
    
    @Bean
    public Trigger orderStatusUpdateTrigger() {
        return TriggerBuilder.newTrigger()
                .forJob(orderStatusUpdateJobDetail())
                .withIdentity("orderStatusUpdateTrigger", "orderTriggers")
                .withDescription("Trigger to run order status update every 5 minutes")
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInMinutes(5)
                        .repeatForever())
                .build();
    }
    
    @Bean
    public SpringBeanJobFactory springBeanJobFactory() {
        AutowiringSpringBeanJobFactory jobFactory = new AutowiringSpringBeanJobFactory();
        jobFactory.setApplicationContext(applicationContext);
        return jobFactory;
    }
    
    @Bean
    public SchedulerFactoryBean scheduler(JobDetail orderStatusUpdateJobDetail, 
                                          Trigger orderStatusUpdateTrigger,
                                          SpringBeanJobFactory springBeanJobFactory) {
        SchedulerFactoryBean schedulerFactory = new SchedulerFactoryBean();
        schedulerFactory.setJobFactory(springBeanJobFactory);
        schedulerFactory.setJobDetails(orderStatusUpdateJobDetail);
        schedulerFactory.setTriggers(orderStatusUpdateTrigger);
        schedulerFactory.setAutoStartup(true);
        schedulerFactory.setApplicationContextSchedulerContextKey("applicationContext");
        
        log.info("Quartz scheduler configured to run order status update job every 5 minutes");
        return schedulerFactory;
    }
    
    /**
     * Custom JobFactory that enables Spring dependency injection in Quartz jobs.
     */
    public static class AutowiringSpringBeanJobFactory extends SpringBeanJobFactory {
        
        private ApplicationContext applicationContext;
        
        public void setApplicationContext(ApplicationContext applicationContext) {
            this.applicationContext = applicationContext;
        }
        
        @Override
        protected Object createJobInstance(org.quartz.spi.TriggerFiredBundle bundle) throws Exception {
            // Get the job class
            Class<?> jobClass = bundle.getJobDetail().getJobClass();
            
            // Try to get the job instance from Spring context first
            try {
                return applicationContext.getBean(jobClass);
            } catch (Exception e) {
                // If not found in context, create instance and autowire it
                Object jobInstance = super.createJobInstance(bundle);
                applicationContext.getAutowireCapableBeanFactory().autowireBean(jobInstance);
                return jobInstance;
            }
        }
    }
}
