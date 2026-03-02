package com.lookup.springlookup.proxylab;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import jakarta.transaction.Transactional;

@Service
public class ProxyExplorer {

	public void externalCall() {
		System.out.println("the external method has started");
		transactionalMethod();
	}
	
	@Transactional
	public void transactionalMethod() {

	    boolean active =
	        TransactionSynchronizationManager.isActualTransactionActive();

	    System.out.println("Transaction Active: " + active);
	}
	

}
