package com.example.service;

import com.example.entity.Employee;
import com.example.repo.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get Employee By Id
    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Add Employee
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee employeeDetails) {

        Employee employee = repository.findById(id).orElse(null);

        if (employee != null) {
            employee.setName(employeeDetails.getName());
            employee.setEmail(employeeDetails.getEmail());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setSalary(employeeDetails.getSalary());

            return repository.save(employee);
        }

        return null;
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // Patch Employee
    public Employee patchEmployee(Long id, Employee employeeDetails) {

        Employee employee = repository.findById(id).orElse(null);

        if (employee != null) {

            if (employeeDetails.getName() != null) {
                employee.setName(employeeDetails.getName());
            }

            if (employeeDetails.getEmail() != null) {
                employee.setEmail(employeeDetails.getEmail());
            }

            if (employeeDetails.getDepartment() != null) {
                employee.setDepartment(employeeDetails.getDepartment());
            }

            if (employeeDetails.getSalary() != null) {
                employee.setSalary(employeeDetails.getSalary());
            }

            return repository.save(employee);
        }

        return null;
    }
}