package com.lookup.springlookup.lifecycle;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class LifeCycleExplorer implements 
		BeanNameAware, 
		BeanFactoryAware, 
		ApplicationContextAware, 
		InitializingBean, 
		DisposableBean{
	
	public LifeCycleExplorer() {
		System.out.println("1. Constructor called");
	}


		@Override
	    public void afterPropertiesSet() {
	        System.out.println("6️ InitializingBean.afterPropertiesSet()");
	    }

	    @Override
	    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		// TODO Auto-generated method stub
	    System.out.println("4. ApplicationContextAware");
		
	    }

	    @Override
	    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
	    	System.out.println("3. BeaFactory Aware "+ beanFactory);
		
	    }

	    @Override
	    public void setBeanName(String name) {
	    	System.out.println("2.BeanNameAware: "+ name);
	    }
	    
	    @PostConstruct
	    public void postConstruct() {
	        System.out.println("5️ @PostConstruct executed");
	    }
	
	    @Override
	    public void destroy() {
	        System.out.println("🔴 DisposableBean.destroy()");
	    }

}
