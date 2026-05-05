package com.qsp.controllers;


import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.dtos.ApiResponse;
import com.qsp.dtos.DemoDto;

@RestController 
public class DemoController {

	@GetMapping("/string")
	public ApiResponse getStringData() {
		return new ApiResponse(true, "string", "Hello Data");
	}
	
	@GetMapping("/array")
	public ApiResponse getArray() {
		return new ApiResponse(true, "array", new int[] {1,2,3,4});
	}
	
	@GetMapping("/collection")
	public ApiResponse getCollection(){
		return new ApiResponse(true, "array", List.of(3,6,7,8));
	}
	
	@GetMapping("/map")
	public ApiResponse getMap(){
		Map<String, Integer> map=Map.of(
				"One",1,
				"Two",2,
				"Three",3,
				"Four",4,
				"Five",5
				);
		return new ApiResponse(true, "object", map); 
	}
	
	@GetMapping("/dto")
	public ApiResponse getDto() {
		return new ApiResponse(true, "object", new DemoDto(10,"Postman"));
	}
}
