package com.example.septaop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UserAOP {
	
	@Pointcut("execution (* com.example.septaop.service.UserService.get*(..))")    //full path with package name, interface mentioned, implementation not allowed
	public void runOnGet() {};
	
	@Before("runOnGet()")
	public void logOnGet(JoinPoint joinPoint) {      //for exactly which method this function is getting called
		System.out.println("In Aspect");
		System.out.println("Before Calling "+ joinPoint.getSignature().getName());
		
	}
	
	@After("runOnGet()")
	public void logOnAfterGet(JoinPoint joinPoint) {      //for exactly which method this function/aspect is getting called
		System.out.println("In Aspect");
		System.out.println("After Calling "+ joinPoint.getSignature().getName()); 
		
		
	}
	
	@Before("runOnSave()")
	public void validate(JoinPoint joinpoint) {
		//how you can take user object
		//if it is invalid how you can return to the controller
	}
	
	
	

}
