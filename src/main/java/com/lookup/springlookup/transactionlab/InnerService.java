package com.lookup.springlookup.transactionlab;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
public class InnerService {

	private final UserRepository userRepository; 
	
	public InnerService(UserRepository userRepository) {
		this.userRepository  = userRepository; 
	}
	
	@Transactional(propagation=Propagation.REQUIRES_NEW)
	public void saveInner() {
		System.out.println("Inner thread started");
		
		userRepository.save(new UserEntity("Inner"));
		
		throw new RuntimeException("Inner failed"); 
		
		
	}
}

