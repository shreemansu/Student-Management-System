package com.qsp.serviceimpl;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qsp.dtos.EmployeeInputDto;
import com.qsp.entity.Employee;
import com.qsp.modelmapper.EmployeeModelMapperUtil;
import com.qsp.repository.EmployeeRepository;
import com.qsp.service.EmployeeService;

import jakarta.transaction.Transactional; 

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeRepository empRepo;
	
	@Autowired
	private EmployeeModelMapperUtil empMapper;

	@Override
	@Transactional
	public String saveEmployeeService(EmployeeInputDto dto) {
		Employee emp=empMapper.employeeInputDtoToEmployeeEntity(dto);
		emp=empRepo.save(emp);
		return "Employee Saved With Id : "+emp.getId();
	}

	@Override
	public Employee getEmployeeByIdService(Integer id) {
		if(! empRepo.existsById(id)) throw new NoSuchElementException("Employee not found with id "+id);
		Employee emp=empRepo.findById(id).get();
		if(!emp.isActive()) throw new NoSuchElementException("Employee not found with id : "+id);
		return emp;
	}

	@Override
	@Transactional 
	public Employee updateEmployeeService(Employee employee) {
		Integer id=employee.getId();
		if(id==null) throw new NullPointerException("Entity Can't have id null");
		if(!empRepo.existsById(id)) throw new NoSuchElementException("Entity not exist with id : "+id);
		Employee emp=empRepo.save(employee);
		return emp;
	}

	@Override
	@Transactional 
	public Employee deleteEmployeeService(Integer id) {
		Optional<Employee> optEmp=empRepo.findById(id);
		if(optEmp.isEmpty()) throw new NoSuchElementException("Employee Not Present With Id : "+id);
		Employee emp=optEmp.get();
		emp.setActive(false);
		empRepo.save(emp);
		return emp;
	}

	@Override
	public Employee makeEmployeeActiveService(Integer id) {
		Optional<Employee> optEmp=empRepo.findById(id);
		if(optEmp.isEmpty()) throw new NoSuchElementException("Employee Not Present With Id : "+id);
		Employee emp=optEmp.get();
		emp.setActive(true);
		emp=empRepo.save(emp);
		return emp;
	}
}
