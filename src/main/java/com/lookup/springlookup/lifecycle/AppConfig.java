package com.lookup.springlookup.lifecycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lookup.springlookup.configlab.A;
import com.lookup.springlookup.configlab.B;

@Configuration
public class AppConfig {

	@Bean
	public A a() {
		return new A(); 
	}
	
	@Bean
	public B b() {
		return new B(a()); 
	}
}
