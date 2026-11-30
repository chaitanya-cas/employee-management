package com.example.employee.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.employee.model.Employee;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    private int id = 1;

    public Employee addEmployee(Employee employee) {

        employee.setId(id++);

        employees.add(employee);

        return employee;
    }

    public List<Employee> getAllEmployees() {

        return employees;
    }

    public Employee getEmployeeById(int id) {

        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public String deleteEmployee(int id) {

        boolean removed = employees.removeIf(
                e -> e.getId() == id
        );

        return removed ? "Deleted successfully! " : "Employee not found";
    }
}