package com.lookup.springlookup.lifecycle;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class CustomBeanPostProcessor implements BeanPostProcessor {

	public Object postProcessBeforeInitialization(Object bean, String beanName) {
	
		
		if(beanName.equals("lifeCycleExplorer")) {
			 System.out.println("🔵 Before Initialization: " + beanName);
		}
		
		return bean; 
	}
	
	
	public Object postProcessAfterInitialization(Object bean, String beanName) {
		
		if(beanName.equals("lifeCycleExplorer")) {
			 System.out.println("🔵 After Initialization: " + beanName);
		}
		return bean; 
	}
	
	
}
