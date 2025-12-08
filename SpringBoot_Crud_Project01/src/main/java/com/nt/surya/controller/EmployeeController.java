package com.nt.surya.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.surya.entity.Employee;
import com.nt.surya.exception.EmployeeNotFoundException;
import com.nt.surya.repository.EmployeeRepository;
import com.nt.surya.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@Autowired
	private EmployeeRepository employeeRepository;

	@PostMapping
	public Employee save(@RequestBody Employee employee) {
		return employeeService.saveEmployee(employee);
	}

	@GetMapping
	public List<Employee> getAll() {
		return employeeService.getAllEmployee();
	}

	@GetMapping("/{id}")
	public Optional<Employee> getById(@PathVariable Long id) {
		return Optional.of(employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID" + id + "not Found")));
	}

	/*
	 * @PutMapping("/{id}") public Employee update(@PathVariable Long
	 * id, @RequestBody Employee employee) { return
	 * employeeService.updateEmployee(id, employee); }
	 */

	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody Employee employee) {

		Employee existingEmp = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID" + id + "Not Found"));
		// Update Fields
		existingEmp.setName(employee.getName());
		existingEmp.setEmail(employee.getEmail());
		existingEmp.setSalary(employee.getSalary());
		// existingEmp.setEmail(employee.getEmail());
		return employeeRepository.save(existingEmp);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID" + id + "not found"));
		employeeService.deleteEmployee(id);
		return "Employee Deleted Successfully";
	}

}
