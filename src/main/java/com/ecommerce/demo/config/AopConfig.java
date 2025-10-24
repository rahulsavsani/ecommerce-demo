package com.ecommerce.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Configuration class to enable AspectJ auto proxy support.
 * 
 * <p>This configuration enables Spring AOP with AspectJ-style annotations,
 * allowing aspects like {@link com.ecommerce.demo.aspect.LoggingAspect} to function.
 * 
 * <p>Features enabled:
 * <ul>
 *   <li>@Aspect annotation support</li>
 *   <li>@Around, @Before, @After advice support</li>
 *   <li>Pointcut expressions</li>
 *   <li>Proxy creation for advised beans</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Configuration
@EnableAspectJAutoProxy
public class AopConfig {
    // Configuration class to enable AOP
    // No additional beans needed - the annotation does the work
}

