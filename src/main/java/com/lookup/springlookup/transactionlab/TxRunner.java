package com.lookup.springlookup.transactionlab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TxRunner implements CommandLineRunner {
	
	private final OuterService outerService; 
	
	public TxRunner(OuterService outerService) {
		this.outerService = outerService; 
	}

	@Override
	public void run(String... args) throws Exception {
		outerService.saveOuter();
	}

}
