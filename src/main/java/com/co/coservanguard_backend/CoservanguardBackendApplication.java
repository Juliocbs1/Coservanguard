package com.co.coservanguard_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoservanguardBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoservanguardBackendApplication.class, args);
	}
	@PostConstruct
    public void init() {
        TimeZone.setDefault(TimeZone.getTimeZone("America/Bogota"));
    }

}
