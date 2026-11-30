package com.example.employee.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.example.employee.model.Employee;

class EmployeeServiceTest {

    EmployeeService service = new EmployeeService();

    @Test
    void testAddEmployee() {

        Employee employee = new Employee();

        employee.setName("Chaitanya");
        employee.setEmail("chaitanya@gmail.com");

        Employee result = service.addEmployee(employee);

        assertEquals(1, result.getId());

        assertEquals("Chaitanya", result.getName());
    }

    @Test
    void testGetAllEmployees() {

        service.addEmployee(
                new Employee(0, "Chaitanya", "chaitanya@gmail.com")
        );

        assertEquals(1, service.getAllEmployees().size());
    }

    @Test
    void testGetEmployeeById() {

        service.addEmployee(
                new Employee(0, "Pavan", "pavan@gmail.com")
        );

        Employee result = service.getEmployeeById(1);

        assertEquals("Pavan", result.getName());
    }

    @Test
    void testDeleteEmployee() {

        service.addEmployee(
                new Employee(0, "Rahul", "rahul@gmail.com")
        );

        String result = service.deleteEmployee(1);

        assertEquals("Deleted successfully", result);
    }
}