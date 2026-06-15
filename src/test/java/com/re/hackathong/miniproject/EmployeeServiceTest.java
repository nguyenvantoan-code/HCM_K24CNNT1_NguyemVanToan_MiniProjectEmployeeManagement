package com.re.hackathong.miniproject;

import com.re.hackathong.miniproject.entity.Employee;
import com.re.hackathong.miniproject.exception.EmployeeNotFoundException;
import com.re.hackathong.miniproject.repository.EmployeeRepository;
import com.re.hackathong.miniproject.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {

        Employee e1 = new Employee(1L,"Nguyen Van A","IT",1000.0);
        Employee e2 = new Employee(2L,"Tran Van B","HR",2000.0);

        when(employeeRepository.findAll()).thenReturn(List.of(e1,e2));

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(2,result.size());
    }

    @Test
    void getById_Found(){

        Employee e = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(e));

        Employee result = employeeService.getById(1L);

        assertEquals("Nguyen Van A",result.getFullName());
    }

    @Test
    void getById_NotFound_ThrowException(){

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class,
                ()->employeeService.getById(1L));
    }

    @Test
    void addEmployee_Success(){

        Employee e = new Employee(null,"Nguyen Van A","IT",1000.0);

        Employee saved = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(saved);

        Employee result = employeeService.addEmployee(e);

        assertNotNull(result.getId());
    }

    @Test
    void deleteEmployee_RemovesCorrectElement(){

        Employee e = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(e));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository,times(1)).delete(e);
    }

}