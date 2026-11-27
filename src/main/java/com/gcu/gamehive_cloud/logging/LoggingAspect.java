package com.gcu.gamehive_cloud.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

	private static final Logger logger =
			LoggerFactory.getLogger(LoggingAspect.class);
	
	@Around("execution(* com.gcu.gamehive_cloud.controller..*(..))")
	public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable 
	{
		String className = joinPoint.getSignature().getDeclaringTypeName();
		String methodName = joinPoint.getSignature().getName();
		
		logger.info("I Have Entered Into {}.{}", className, methodName);
		
		try 
		{
			Object result = joinPoint.proceed();
			logger.info("Now Exiting from {}.{}", className, methodName);
			return result;
		} catch (Exception e) {
			logger.error("An Exception Error in {}.{} : {}", className, methodName, e.getMessage(), e);
			throw e;
		}
	}
}
