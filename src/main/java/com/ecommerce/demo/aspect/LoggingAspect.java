package com.ecommerce.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Aspect for logging method execution in controller and service layers.
 * 
 * <p>This aspect automatically logs:
 * <ul>
 *   <li>Method entry with parameters</li>
 *   <li>Method exit with return value</li>
 *   <li>Execution time</li>
 *   <li>Exception details if thrown</li>
 * </ul>
 * 
 * <p>Applied to:
 * <ul>
 *   <li>All methods in controller package</li>
 *   <li>All methods in service package</li>
 * </ul>
 * 
 * @author Rahul Savsani
 * @version 1.0
 * @since 1.0
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    /**
     * Pointcut for all methods in the controller package.
     */
    @Pointcut("execution(* com.ecommerce.demo.controller..*(..))")
    public void controllerMethods() {
    }

    /**
     * Pointcut for all methods in the service package.
     */
    @Pointcut("execution(* com.ecommerce.demo.service..*(..))")
    public void serviceMethods() {
    }

    /**
     * Advice that logs method entry, exit, execution time, and exceptions.
     * 
     * <p>Applies to all controller and service methods.
     * 
     * @param joinPoint the proceeding join point
     * @return the result of the method execution
     * @throws Throwable if the method throws an exception
     */
    @Around("controllerMethods() || serviceMethods()")
    public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();
        
        // Get method parameters
        Object[] args = joinPoint.getArgs();
        String parameters = Arrays.stream(args)
                .map(this::formatParameter)
                .collect(Collectors.joining(", "));

        // Log method entry
        log.info("▶ ENTERING: {}.{}() with parameters: [{}]", 
                className, methodName, parameters);

        long startTime = System.currentTimeMillis();
        Object result = null;
        
        try {
            // Execute the actual method
            result = joinPoint.proceed();
            
            long executionTime = System.currentTimeMillis() - startTime;
            
            // Log method exit with return value
            log.info("◀ EXITING: {}.{}() | Execution Time: {} ms | Return: {}", 
                    className, methodName, executionTime, formatReturnValue(result));
            
            return result;
            
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            
            // Log exception
            log.error("✖ EXCEPTION in {}.{}() | Execution Time: {} ms | Exception: {} - {}", 
                    className, methodName, executionTime, 
                    e.getClass().getSimpleName(), e.getMessage());
            
            throw e;
        }
    }

    /**
     * Formats a parameter for logging.
     * 
     * @param param the parameter to format
     * @return formatted string representation of the parameter
     */
    private String formatParameter(Object param) {
        if (param == null) {
            return "null";
        }
        
        String paramType = param.getClass().getSimpleName();
        
        // For primitive types and strings, show the value
        if (param instanceof String || param instanceof Number || 
            param instanceof Boolean || param instanceof Character) {
            return String.format("%s=%s", paramType, param);
        }
        
        // For other objects, just show the type and hash
        return String.format("%s@%s", paramType, Integer.toHexString(param.hashCode()));
    }

    /**
     * Formats a return value for logging.
     * 
     * @param returnValue the return value to format
     * @return formatted string representation of the return value
     */
    private String formatReturnValue(Object returnValue) {
        if (returnValue == null) {
            return "null";
        }
        
        String returnType = returnValue.getClass().getSimpleName();
        
        // For ResponseEntity, include status code
        if (returnType.equals("ResponseEntity")) {
            return String.format("ResponseEntity[status=%s]", 
                    returnValue.toString().contains("200") ? "200 OK" : 
                    returnValue.toString().contains("201") ? "201 CREATED" :
                    returnValue.toString().contains("400") ? "400 BAD_REQUEST" :
                    returnValue.toString().contains("404") ? "404 NOT_FOUND" :
                    returnValue.toString().contains("500") ? "500 INTERNAL_SERVER_ERROR" : "Unknown");
        }
        
        // For primitive types and strings, show the value
        if (returnValue instanceof String || returnValue instanceof Number || 
            returnValue instanceof Boolean) {
            return String.format("%s=%s", returnType, returnValue);
        }
        
        // For collections, show size
        if (returnValue instanceof java.util.Collection) {
            return String.format("%s[size=%d]", returnType, 
                    ((java.util.Collection<?>) returnValue).size());
        }
        
        // For other objects, just show the type
        return returnType;
    }
}

