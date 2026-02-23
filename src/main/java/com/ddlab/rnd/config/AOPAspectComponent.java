package com.ddlab.rnd.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import com.ddlab.rnd.entity.Employee;

@Aspect
@Component
//@Configuration
//@EnableAspectJAutoProxy
public class AOPAspectComponent {
	
	
	@AfterThrowing(value = "execution(* com.ddlab.rnd.service.CrudService.*(..))", throwing = "ex")
	public void afterThrowing(JoinPoint joinPoint, Exception ex) {
		System.out.println("Throwing exception ..."+ex.getMessage());
	}
	
//	@Before("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	@After("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	@AfterReturning("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	@AfterThrowing("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	public void hookup(JoinPoint joinPoint) {
//		System.out.println("******************* ALL ANNOTATIONS *********************");
//		Signature signature =  joinPoint.getSignature(); // org.aspectj.lang.Signature
//		System.out.println("Method Name : " + signature.getName()); // m1
//		Object[] args = joinPoint.getArgs();
//		for (Object obj : args) {
//			System.out.println("Method Arguments : " + obj);// Employee(id=123, name=John), Param-1
//		}
//		Class returnType = ((MethodSignature) signature).getReturnType();
//		System.out.println("Method Return Type: "+returnType); //class com.ddlab.rnd.entity.Employee
//		System.out.println("******************* ALL ANNOTATIONS *********************");
//	}

//	@Before("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	public void logBeforeMethod(JoinPoint joinPoint) {
//		System.out.println(".............. Before Execution ................ ");
//		System.out.println("Method Name : " + joinPoint.getSignature().getName()); //create
//		Class returnTypeClz = joinPoint.getSignature().getDeclaringType();
//		System.out.println("Declaring Class: "+returnTypeClz);
//		String returnTypeName = joinPoint.getSignature().getDeclaringTypeName();
//		System.out.println("Return Type Name: "+returnTypeName);
//		Object[] args = joinPoint.getArgs();
//		for (Object obj : args) {
//			System.out.println("Argument : " + obj); //Employee(id=123, name=John)
//		}
//		Object targetObject = joinPoint.getTarget();
//		System.out.println("Target Object: "+targetObject); // com.ddlab.rnd.service.CrudService@294aba23
//	}
//	
//	@AfterReturning("execution(* com.ddlab.rnd.service.CrudService.*(..))")
//	public void logAfterReturningAllMethods(JoinPoint joinPoint) throws Throwable {
//		System.out.println(".............. After Returning Execution ................ ");
//		System.out.println("Method Name : " + joinPoint.getSignature().getName());
//		
//		Signature signature =  joinPoint.getSignature();
//		Class returnType = ((MethodSignature) signature).getReturnType();
//		System.out.println("Return Type: "+returnType);
//		
////		Class returnTypeClz = joinPoint.getSignature().getDeclaringType();
////		System.out.println("Declaring Class: "+returnTypeClz); // class com.ddlab.rnd.service.CrudService
////		String returnTypeName = joinPoint.getSignature().getDeclaringTypeName(); //class com.ddlab.rnd.service.CrudService
////		System.out.println("Return Type Name: "+returnTypeName);
//		
//		Object[] args = joinPoint.getArgs();
//		for (Object obj : args) {
//			System.out.println("Argument : " + obj);
//		}
//		Object targetObject = joinPoint.getTarget();
//		System.out.println("Target Object : "+targetObject);
//	}

}
