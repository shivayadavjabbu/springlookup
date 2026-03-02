package com.lookup.springlookup.scopelab;

import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

	public SingletonBean() {
		System.out.println("🟢 SingletonBean created -> " + this);
	}
}
