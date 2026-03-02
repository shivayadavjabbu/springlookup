package com.lookup.springlookup.scopelab;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ScopeController {

	private final SingletonBean singletonBean; 
	private final PrototypeBean prototypeBean; 
	private final ObjectProvider<PrototypeBean> prototypeProvider; 
	private final RequestBean requestBean;
	
	
	public ScopeController(
			SingletonBean singletonBean, 
			PrototypeBean prototypeBean,
			RequestBean requestBean, 
			ObjectProvider<PrototypeBean> prototypeProvider) {

		this.singletonBean = singletonBean;
		this.prototypeBean = prototypeBean;
		this.requestBean = requestBean;
		this.prototypeProvider = prototypeProvider; 
	} 
	
	
	 @GetMapping("/scope")
    public String testScope() {

        System.out.println("---- New HTTP Request ----");

        System.out.println("Singleton -> " + singletonBean);
        System.out.println("Prototype (injected) -> " + prototypeBean);
        System.out.println("Prototype (provider) -> " + prototypeProvider.getObject());
        System.out.println("RequestBean -> " + requestBean);
        System.out.println("RequestBean class -> " + requestBean.getClass());

        return "Check console";
    }
	
	
	
	
	
	
}
