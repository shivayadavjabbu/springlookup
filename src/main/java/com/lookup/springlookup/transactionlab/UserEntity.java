package com.lookup.springlookup.transactionlab;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class UserEntity {
	
	@Id
	@GeneratedValue
	private long id; 
	
	private String userName;

	public UserEntity() {}
	
	public UserEntity(String userName) {
		this.userName = userName; 
	}
}
