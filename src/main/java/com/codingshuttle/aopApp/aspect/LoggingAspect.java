package com.codingshuttle.aopApp.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

	@Before("excecution(* com.codingshuttle.aopApp.services.Impl.ShipmentServiceImpl.*(..))")
	public void beforeShipmentServiceMethods(JoinPoint joinPoint) {
		log.info("Beforemethod call: {}", joinPoint.getSignature());
	}
}
