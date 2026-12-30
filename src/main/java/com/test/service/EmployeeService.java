package com.test.service;

import org.springframework.stereotype.Service;

import com.test.entity.Employee;
import com.test.repo.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {

        return employeeRepository.save(employee);
    }

    public Employee getEmployee(Integer id) {

        return employeeRepository.findById(id);
    }
}