package com.qsp.controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/common")
public class CommonApi {
	
	@GetMapping
	public String getApi() {
		return "GET";
	}
	
	@GetMapping("/get2")
	public String getApi2() {
		return "GET2";
	}
	
	@PostMapping
	public String postApi() {
		return "POST";
	}
	
	@PutMapping
	public String putApi() {
		return "PUT";
	}
	
	@DeleteMapping
	public String deleteApi() {
		return "DELETE";
	}
}
