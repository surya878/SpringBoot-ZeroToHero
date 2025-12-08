package com.nt.surya.service.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.surya.entity.Employee;
import com.nt.surya.repository.EmployeeRepository;
import com.nt.surya.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		log.debug("Saving employee: {}", employee);
		return employeeRepository.save(employee);
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		log.info("Updating employee ID: {}", id);
		Employee existing = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee Not Found"));
		 log.debug("Updated employee object: {}", existing);
		return employeeRepository.save(existing);
	}

	@Override
	public List<Employee> getAllEmployee() {
		 log.debug("Fetching all employees from DB");
		return employeeRepository.findAll();
	}

	@Override
	public Optional<Employee> getEmployeeId(Long id) {
		 log.debug("Fetching employee by ID: {}", id);
		return employeeRepository.findById(id);
	}

	@Override
	public void deleteEmployee(Long id) {
		log.warn("Deleting employee with ID: {}", id);
		employeeRepository.deleteById(id);

	}

}
