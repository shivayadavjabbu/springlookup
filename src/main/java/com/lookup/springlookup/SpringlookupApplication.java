package com.lookup.springlookup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.lookup.springlookup.startup.StartupEventLogger;

@SpringBootApplication
public class SpringlookupApplication {

	public static void main(String[] args) {
		SpringApplication app = new  SpringApplication(SpringlookupApplication.class);
		
		app.addListeners(new StartupEventLogger());
		
		app.run(args); 
	}

}
