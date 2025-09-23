package com.in28minutes.spring.learn.springframework.data;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class DataService {

	public List<Integer> getData() {
		System.out.println(this.toString()  +" Inside getData()");
		return Arrays.asList(1,2,3,4,5,6);
	}
}