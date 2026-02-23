package com.ddlab.rnd.service;

import org.springframework.stereotype.Service;

import com.ddlab.rnd.entity.Employee;

@Service
public class CrudService {
	
	public Employee m1(Employee e, String param1, int param2) {
		System.out.println("---------Service Method BEGIN----------");
		System.out.println("Employee Details : " + e);
		if(param1 == null) throw new NullPointerException("Param1 cannot be null");
		System.out.println("---------Service Method END----------");
		Employee newEmp = new Employee(1234, "John Abraham");
		return newEmp;
	}

//	public void create(Employee e) {
//		System.out.println("---------BEGIN----------");
//		System.out.println("Employee Details : " + e);
//		System.out.println("---------END----------");
//	}
//
//	public Employee createUpdateObtain(Employee e, String param1, int param2) {
//		System.out.println("---------Service Method BEGIN----------");
//		System.out.println("Employee Details : " + e);
//		System.out.println("---------Service Method END----------");
//
//		return e;
//	}
//
//	public Employee methodThrowsException(Employee e, String param1, int param2) {
//		System.out.println("---------Service Method BEGIN----------");
//		System.out.println("Employee Details : " + e);
//		if (e.getId() == null)
//			throw new NullPointerException("Id cannot be null");
//		System.out.println("---------Service Method END----------");
//
//		return e;
//	}

//	@TrackExecutionTime
//	public void performSlowOperation() {
//		System.out.println("Operation Started ....");
//		try {
//			TimeUnit.SECONDS.sleep(5);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		System.out.println("Operation Completed ....");
//	}

}
