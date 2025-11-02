package com.codewithsam.spring_store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStoreApplication {

	public static void main(String[] args) {

//		var orderService = new OrderService(new StripePaymentService());

		var context = SpringApplication.run(SpringStoreApplication.class, args);
		var orderService = context.getBean(OrderService.class);
		orderService.processOrder();
	}

}
