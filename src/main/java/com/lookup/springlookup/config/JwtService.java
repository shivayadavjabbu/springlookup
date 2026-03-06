package com.lookup.springlookup.config;

import org.springframework.stereotype.Service;

@Service
public class JwtService {

	private final JwtProperties jwtProperties; 
	
	public JwtService(JwtProperties jwtProperties) {
		this.jwtProperties = jwtProperties; 
	}
	
	public void printConfig() {
        System.out.println("JWT Secret: " + jwtProperties.getSecret());
        System.out.println("JWT Expiration: " + jwtProperties.getExpiration());
        System.out.println("JWT Issuer: " + jwtProperties.getIssuer());
    }
}
