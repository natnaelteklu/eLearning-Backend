package com.elearning;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@EnableScheduling
public class ElearningApplication extends SpringBootServletInitializer {
   
	@Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(ElearningApplication.class);
    }
	
//	 @PostConstruct
//	    public void init() {
//	        try {
//	            // Create a custom TrustManager that trusts all certificates
//	            TrustManager[] trustAllCertificates = new TrustManager[]{new TrustAllCertificates()};
//
//	            // Create an SSLContext with the custom TrustManager
//	            SSLContext sslContext = SSLContext.getInstance("TLS");
//	            sslContext.init(null, trustAllCertificates, new java.security.SecureRandom());
//
//	            // Set the custom SSLContext as the default SSLContext
//	            SSLContext.setDefault(sslContext);
//	        } catch (Exception e) {
//	            // Handle any exceptions that might occur during SSLContext setup
//	            e.printStackTrace();
//	        }
//	    }
    
    public static void main(String[] args) {	
 
        SpringApplication.run(ElearningApplication.class, args);
    	System.out.println("Hibir LMS Working");
    }

	@GetMapping("/testone")
	public String get() {
		return "Successfully Deployed";
	}
	
}
