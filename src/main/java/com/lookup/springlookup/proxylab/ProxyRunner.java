package com.lookup.springlookup.proxylab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProxyRunner implements CommandLineRunner{

	private final ProxyExplorer proxyExplorer; 
	
	public ProxyRunner(ProxyExplorer proxyExplorer){
		
		this.proxyExplorer = proxyExplorer; 
		
	}
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println("Bean class -> "
                + proxyExplorer.getClass());

		proxyExplorer.externalCall();
		
		proxyExplorer.transactionalMethod();
	}

}
