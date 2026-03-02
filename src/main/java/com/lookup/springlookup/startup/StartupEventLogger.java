package com.lookup.springlookup.startup;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;

public class StartupEventLogger implements ApplicationListener<ApplicationEvent>{

	@Override
	public void onApplicationEvent(ApplicationEvent event) {
		
		System.out.println("------------------------------------------------------");
		System.out.println("Event thread "+ event.getClass().getSimpleName()); 
		System.err.println("THREAD " + Thread.currentThread().getName());
		System.out.println("--------------------------------------------------------");
	}

	
}
