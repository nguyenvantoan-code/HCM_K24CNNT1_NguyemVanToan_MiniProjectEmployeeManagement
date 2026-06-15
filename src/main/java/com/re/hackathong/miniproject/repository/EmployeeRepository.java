package com.re.hackathong.miniproject.repository;

import com.re.hackathong.miniproject.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}