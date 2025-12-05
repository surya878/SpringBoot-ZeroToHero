package com.nt.surya.service;

import java.util.List;
import java.util.Optional;

import com.nt.surya.entity.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee employee);

	Employee updateEmployee(Long id, Employee employee);

	List<Employee> getAllEmployee();

	Optional<Employee> getEmployeeId(Long id);

	void deleteEmployee(Long id);
}
