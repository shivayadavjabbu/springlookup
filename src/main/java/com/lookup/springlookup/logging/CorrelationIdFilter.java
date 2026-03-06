package com.lookup.springlookup.logging;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

public class CorrelationIdFilter implements Filter{
	
	private static final String CORRELATION_ID = "correlationId";

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		
		String correlationId = UUID.randomUUID().toString();
		
		MDC.put(CORRELATION_ID, correlationId);
		
		try {
            chain.doFilter(request, response);
        } finally {
            MDC.remove(CORRELATION_ID);
        }
		
	}

}
