package com.codingshuttle.aopApp.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

//@Aspect
@Component
@Slf4j
public class LoggingAspect {

	@Before("excecution(* com.codingshuttle.aopApp.services.Impl.ShipmentServiceImpl.orderPackage(..))")
	public void beforeShipmentServiceMethods(JoinPoint joinPoint) {
		log.info("Beforemethod call: {}", joinPoint.getSignature());
		log.info("Beforemethod call: {}", joinPoint.getKind());
	}

	@Before("excecution(* orderPackage(..))")
	public void beforeOrderPAckage() {
		log.info("Before orderPackage called from LoggingAspect");
	}

	@Before("within (com.codingshuttle.aopApp.services.Impl.*)")
	public void beforeServiceImplCalls() {
		log.info("Service Impl calls");
	}

	@Before("@annotation(org.springframework.transaction.annotation.Transactional)")
	public void beforeTransactionalAnnotationCalls() {
		log.info("Before Transactional Annotation Calls");
	}
	
	@Before("@annotation(com.codingshuttle.aopApp.aspect.MyLogging)")
	public void beforeMyLoggingAnnotationCalls() {
		log.info("Before MyLogging Annotation Calls");
	}
	
	@Pointcut("@annotation(com.codingshuttle.aopApp.aspect.MyLogging) && within (com.codingshuttle.aopApp..*)")
	public void myLoggingAndaopAppMethodsPointCut() {
		
	}
	
	@Before("myLoggingAndaopAppMethodsPointCut")
	public void callPointCutExpressionExmaple() {
		log.info("callPointCutExpressionExmaple");
	}

}
