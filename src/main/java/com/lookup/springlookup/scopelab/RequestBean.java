package com.lookup.springlookup.scopelab;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component
@RequestScope
public class RequestBean {

	public RequestBean() {
		System.out.println("This is a request  scope it is created for every request in the start of project as well if any "
				+ "singleton beans needed for " + this);
	}
}
