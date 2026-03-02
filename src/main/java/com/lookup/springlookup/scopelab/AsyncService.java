package com.lookup.springlookup.scopelab;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;

@Service
public class AsyncService {

	private final RequestBean requestBean; 
	private final SingletonBean singletonBean; 
	
	public AsyncService(
			RequestBean requestBean,
			SingletonBean singletonBean) {
		this.requestBean = requestBean;
		this.singletonBean = singletonBean; 
	}
	
	@Async
	public void asyncMethod() {
		System.out.println("RequestAttributes in async -> "
		        + RequestContextHolder.getRequestAttributes());
		System.out.println("Current new thread is " + Thread.currentThread().getName());
		System.out.println("Singleton Bean" +singletonBean);
		System.out.println("Request Bean" +requestBean);
		
	}
	
	
}
