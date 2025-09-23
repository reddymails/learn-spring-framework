package com.in28minutes.spring.learn.springframework.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.in28minutes.spring.learn.springframework.data.DataService;

@Component
public class BusinessService {
	
	@Autowired
	private DataService dataService;
	
	public long getSum() {
		System.out.println(this.toString()  +" Inside getSum()");
		return 	dataService.getData().stream().reduce(Integer::sum).get();
	}
}