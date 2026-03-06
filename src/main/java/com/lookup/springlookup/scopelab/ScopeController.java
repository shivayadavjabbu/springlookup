package com.lookup.springlookup.scopelab;



import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.support.ScopeNotActiveException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;


@RestController
public class ScopeController {

	private final SingletonBean singletonBean; 
	private final PrototypeBean prototypeBean; 
	private final ObjectProvider<PrototypeBean> prototypeProvider; 
	private final RequestBean requestBean;
	private final AsyncService asyncService;

	
	
	public ScopeController(
			SingletonBean singletonBean, 
			PrototypeBean prototypeBean,
			RequestBean requestBean, 
			ObjectProvider<PrototypeBean> prototypeProvider,
			AsyncService asyncService) {

		this.singletonBean = singletonBean;
		this.prototypeBean = prototypeBean;
		this.requestBean = requestBean;
		this.prototypeProvider = prototypeProvider; 
		this.asyncService = asyncService; 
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
	
	
	 @GetMapping("/async-scope")
	 public String asyncScope() {
		 System.out.println("RequestAttributes in controller -> "
			        + RequestContextHolder.getRequestAttributes());

		 try {
			 asyncService.asyncMethod();
		 }catch(ScopeNotActiveException e) {
			 e.printStackTrace(); 
		 }
	     

	     return "Async triggered";
	 }
}
