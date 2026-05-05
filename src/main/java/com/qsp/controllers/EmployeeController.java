package com.qsp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.dtos.ApiResponse;
import com.qsp.dtos.EmployeeInputDto;
import com.qsp.entity.Employee;
import com.qsp.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
	private EmployeeService empService;
	
//	@PostMapping
//	public ApiResponse addEmployeecontroller(@RequestBody EmployeeInputDto empdto) {
//		String serviceResponse=empService.saveEmployeeService(empdto);
//		return new ApiResponse(true, "string", serviceResponse);
//	}
	
	//***********ResponseEntity is mainly used for Handling Exception**************
	
	@PostMapping
	public ResponseEntity<ApiResponse> addEmployeecontroller(@RequestBody EmployeeInputDto empdto) {
		String serviceResponse=empService.saveEmployeeService(empdto);
		ApiResponse response=new ApiResponse(true, "string", serviceResponse);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.CREATED);
	}
	
	@GetMapping 
	public ApiResponse getEmployeeByIdController(@RequestParam(name = "id",required = false, defaultValue = "0") Integer id) {
		Employee emp=empService.getEmployeeByIdService(id);
		return new ApiResponse(true, "object", emp);
	}
	@PutMapping
	public ApiResponse updateEmployeeController(@RequestBody Employee employee) {
		Employee serviceResponse=empService.updateEmployeeService(employee);
		return new ApiResponse(true, "object", serviceResponse); 
	}
	@DeleteMapping("/{id}")
	public ApiResponse deleteEmployeeController(@PathVariable("id") Integer id) {
		Employee emp=empService.deleteEmployeeService(id);
		return new ApiResponse(true, "object", emp);  
	}
	
//	@ExceptionHandler(NoSuchElementException.class)
//	public ApiResponse handleNoSuchElementException(NoSuchElementException ex) {
//		return new ApiResponse(false, "string", ex.getMessage());
//	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponse> makeUserActiveController(@PathVariable("id") Integer id){
		Employee employee=empService.makeEmployeeActiveService(id);
		ApiResponse response=new ApiResponse(true, "object", employee);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}
}
