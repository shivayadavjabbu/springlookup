package com.lookup.springlookup.transactionlab;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.lookup.springlookup.entity.UserEntity;
import com.lookup.springlookup.entity.UserRepository;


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
	
	//here the exception is handled so even it throws the exception is will not roll back because the
	// exception is handled and transaction thinks it is part of logic. 
	//It only stops the transaction when the custom exception is not handled.
	//But when we write the custom exception and wants to roll back then 
	// we need add rollbackfor= Exception.class
	@Transactional
	public void checkedException() throws CustomCheckedException {
		
		userRepository.save(new UserEntity("Checked"));
		
		throw new CustomCheckedException("checked failure");
	}
}

