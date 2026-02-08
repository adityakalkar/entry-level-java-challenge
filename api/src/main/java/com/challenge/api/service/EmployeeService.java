package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeEntity;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        EmployeeEntity employee1 = new EmployeeEntity();
        employee1.setUuid(UUID.randomUUID());
        employee1.setFirstName("Aditya");
        employee1.setLastName("Kalkar");
        employee1.setFullName("Aditya Kalkar");
        employee1.setSalary(250000);
        employee1.setAge(21);
        employee1.setJobTitle("Software Engineer");
        employee1.setEmail("aditya.kalkar@example.com");
        employee1.setContractHireDate(Instant.parse("2026-02-08T00:00:00Z"));
        employee1.setContractTerminationDate(null);

        EmployeeEntity employee2 = new EmployeeEntity();
        employee2.setUuid(UUID.randomUUID());
        employee2.setFirstName("Jane");
        employee2.setLastName("Smith");
        employee2.setFullName("Jane Smith");
        employee2.setSalary(85000);
        employee2.setAge(28);
        employee2.setJobTitle("Product Manager");
        employee2.setEmail("jane.smith@example.com");
        employee2.setContractHireDate(Instant.parse("2022-06-01T00:00:00Z"));
        employee2.setContractTerminationDate(null);

        employees.add(employee1);
        employees.add(employee2);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(emp -> emp.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with UUID: " + uuid));
    }

    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        employee.setFullName(employee.getFirstName() + " " + employee.getLastName());
        employees.add(employee);
        return employee;
    }
}
