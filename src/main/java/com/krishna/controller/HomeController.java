package com.krishna.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "asd";
	}

	@GetMapping("/getUser")
	public String getUser() {
		return "Welcome";
	}

}
