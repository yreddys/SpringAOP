package com.test.repo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.test.entity.Employee;

@Repository
public class EmployeeRepository {

	private final Map<Integer, Employee> employeeMap = new HashMap<>();

	public Employee save(Employee employee) {

		employeeMap.put(employee.getId(), employee);

		return employee;
	}

	public Employee findById(Integer id) {

		return employeeMap.get(id);
	}
}