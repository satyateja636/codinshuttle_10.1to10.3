package com.codingshuttle.aopApp.services.impl;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.codingshuttle.aopApp.services.Impl.ShipmentServiceImpl;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class ShipmentServiceImplTest {

	@Autowired
	private ShipmentServiceImpl shipmentService;
	
	@Test
	void aopTestOrderPackage() {
		String orderString =shipmentService.orderPackage(4L);
		log.info(orderString);
	}
	
	@Test
	void aopTestTrackPackage() {
		shipmentService.tracePackage(4L);
	}
}
