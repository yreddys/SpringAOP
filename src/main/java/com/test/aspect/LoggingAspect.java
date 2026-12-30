
package com.test.aspect;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

	// Before Controller execution - print request
	@Before("execution(* com.test.controller.*.*(..))")
	public void logControllerBefore(JoinPoint joinPoint) {

		System.out.println("Controller Method: " + joinPoint.getSignature().getName());

		System.out.println("Request Data: " + Arrays.toString(joinPoint.getArgs()));
	}

	// Before Service execution - print request
	@Before("execution(* com.test.service.*.*(..))")
	public void logServiceBefore(JoinPoint joinPoint) {

		System.out.println("Service Method: " + joinPoint.getSignature().getName());

		System.out.println("Service Arguments: " + Arrays.toString(joinPoint.getArgs()));
	}

	// After successful Controller execution - print response
	@AfterReturning(pointcut = "execution(* com.test.controller.*.*(..))", returning = "response")
	public void logControllerAfter(Object response) {

		System.out.println("Response Data: " + response);
	}

	// After successful Service execution - print response
	@AfterReturning(pointcut = "execution(* com.test.service.*.*(..))", returning = "response")
	public void logServiceAfter(Object response) {

		System.out.println("Response Data: " + response);
	}
}
