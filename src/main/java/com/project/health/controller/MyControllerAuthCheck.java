package com.project.health.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


public class MyControllerAuthCheck {
	
//	@GetMapping
//	public String home(@AuthenticationPrincipal OAuth2User principal) {
//		return "Welcome Home"+principal.getAttributes();
//	}
	
	@GetMapping("/about")
	public String about() {
		return "About us";
	}
	
	@GetMapping("/contact")
	public String contact() {
		return "Contact Us";
	}
	
}
