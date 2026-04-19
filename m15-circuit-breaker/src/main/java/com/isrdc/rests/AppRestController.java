package com.isrdc.rests;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class AppRestController {
	@GetMapping("/pro")
	@CircuitBreaker(fallbackMethod = "proFallBack", name = "circuitbreaker1")
	public String process() {
		System.out.println("Regular flow: inside AppRestController: process(/pro)");
		
		int y = 10/0;
		
		return "Regular flow: inside AppRestController: process(/pro)";
	}
	
	public String proFallBack(Throwable throwable) {
		System.out.println("fallback flow: inside AppRestController: proFallBack");
		
		return "fallback flow: inside AppRestController: proFallBack";
	}
}
