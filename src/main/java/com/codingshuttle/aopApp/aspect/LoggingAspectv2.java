package com.codingshuttle.aopApp.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspectv2 {

	@Before("allServiceMethodsPointCut()")
	public void beforeServiceMethodCalls(JoinPoint joinPoint) {
		log.info("Before advice method call, {}", joinPoint.getSignature());
	}
	
	@After("allServiceMethodsPointCut()")
	public void afterServiceMethodCalls(JoinPoint joinPoint) {
		log.info("After advice method call, {}", joinPoint.getSignature());
	}
	
	@AfterReturning(value = "allServiceMethodsPointCut()", returning = "returnedObj")
	public void afterReturningServiceMethodCalls(JoinPoint joinPoint, Object returnedObj) {
		log.info("AfterReturning advice method call, {}", joinPoint.getSignature());
		log.info("AfterReturning returning return value {}", returnedObj);
	}
	
	@AfterThrowing(value = "allServiceMethodsPointCut()")
	public void afterReturningServiceMethodCallsThrows(JoinPoint joinPoint) {
		log.info("AfterThrowing advice method call, {}", joinPoint.getSignature());
	}
	
	@Around("allServiceMethodsPointCut()")
	public Object logExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{
		Long startTime = System.currentTimeMillis();
		Object returnedValue = proceedingJoinPoint.proceed();
		Long endTime = System.currentTimeMillis();
		Long diff = endTime - startTime;
		log.info("Time taken for {} is {}", proceedingJoinPoint.getSignature(), diff);
		return returnedValue;

	}
	
	@Pointcut("execution(* com.codingshuttle.aopApp.services.Impl.*.*(..))")
	public void allServiceMethodsPointCut() {
		
	}
}
