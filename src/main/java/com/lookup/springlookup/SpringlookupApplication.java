package com.lookup.springlookup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.lookup.springlookup.config.JwtProperties;
import com.lookup.springlookup.startup.StartupEventLogger;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class SpringlookupApplication {

	public static void main(String[] args) {
		SpringApplication app = new  SpringApplication(SpringlookupApplication.class);
		
		app.addListeners(new StartupEventLogger());
		
		app.run(args); 
	}

}
