package com.re.hackathong.miniproject.service;
import com.re.hackathong.miniproject.entity.Employee;
import com.re.hackathong.miniproject.exception.EmployeeNotFoundException;
import com.re.hackathong.miniproject.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {

        log.info("Get all employees");

        return employeeRepository.findAll();
    }

    public Employee getById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });
    }

    public Employee addEmployee(Employee employee) {

        log.info("Add employee: {}", employee.getFullName());

        employee.setId(null);

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });

        existing.setFullName(employee.getFullName());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());

        return employeeRepository.save(existing);
    }

    public void deleteEmployee(Long id) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });

        employeeRepository.delete(existing);

        log.info("Deleted employee {}", id);
    }
}