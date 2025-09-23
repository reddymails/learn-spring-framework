package com.in28minutes.spring.learn.springframework.enterprise.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.in28minutes.spring.learn.springframework.business.BusinessService;

@Component
public class MyWebController {

	@Autowired
	private BusinessService businessService;
	
	public long returnValueFrombsuinessService() {
		System.out.println(this.toString()  +" Inside returnValueFrombsuinessService()");
		return businessService.getSum();
	}
}
