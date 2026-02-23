package com.ddlab.rnd;

import java.time.Duration;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.ddlab.rnd.entity.Employee;
import com.ddlab.rnd.service.CrudService;

@Component
public class AutoRun {
	
	@Autowired
	private CrudService service;

	@EventListener(ApplicationReadyEvent.class)
	public void run() {
		Instant start = Instant.now();
		System.out.println("App started running ...");
		Employee emp = new Employee(123, "John");
		service.m1(emp,null, 123);
		
		System.out.println("Executed successfully ...");
		
		Instant end = Instant.now();
		
		long minutes = Duration.between(start, end).toMinutes();
	}
}
