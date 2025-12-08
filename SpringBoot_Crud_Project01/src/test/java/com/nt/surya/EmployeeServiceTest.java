package com.nt.surya;

import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.nt.surya.entity.Employee;
import com.nt.surya.repository.EmployeeRepository;
import com.nt.surya.service.impl.EmployeeServiceImpl;

public class EmployeeServiceTest {

	@Mock
	private EmployeeRepository employeeRepository;

	@InjectMocks
	private EmployeeServiceImpl employeeServiceImpl;

	public EmployeeServiceTest() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testGetAllEmployees() {
	        when(employeeRepository.findAll()).thenReturn(List.of(new Employee()));
	        List<Employee> list = employeeServiceImpl.getAllEmployee();
	        assertNotNull(list);
	    }

	private void assertNotNull(List<Employee> list) {
		// TODO Auto-generated method stub
		
	}
}
