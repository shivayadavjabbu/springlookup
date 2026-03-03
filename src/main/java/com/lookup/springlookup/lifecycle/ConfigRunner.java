package com.lookup.springlookup.lifecycle;

import org.springframework.boot.CommandLineRunner;

import com.lookup.springlookup.configlab.A;
import com.lookup.springlookup.configlab.B;

public class ConfigRunner implements CommandLineRunner{
	
	private final A a; 
	
	private final B b; 
	
	public ConfigRunner(
			A a, 
			B b) {
		
		this.a = a; 
		this.b = b; 
		
	}

	@Override
	public void run(String... args) throws Exception {
		 System.out.println("Injected A -> " + a);
	     System.out.println("Injected B -> " + b);
		
	}

}
