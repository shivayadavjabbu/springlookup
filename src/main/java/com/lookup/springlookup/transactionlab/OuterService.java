package com.lookup.springlookup.transactionlab;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lookup.springlookup.entity.UserRepository;

@Service
public class OuterService {
	private final UserRepository userRepository; 
	private final InnerService innerService; 
	
	public OuterService(
			UserRepository userRepository,
			InnerService innerService) {
		this.userRepository = userRepository; 
		this.innerService = innerService; 
	}
	
	@Transactional
	public void saveOuter() {
//		userRepository.save(new UserEntity("Outer")); 
		
		try {
			innerService.saveInner();
		}catch(Exception e) {
			 System.out.println("Inner failed");
		}
		System.out.println("Outer completed");
		
		
		try {
			innerService.checkedException();
		} catch (Exception e) {
			System.out.println("Caught the custom exception");
		}
		
	}
	
}
