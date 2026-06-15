package com.re.hackathong.miniproject;


import com.re.hackathong.miniproject.controller.EmployeeController;
import com.re.hackathong.miniproject.entity.Employee;
import com.re.hackathong.miniproject.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    EmployeeService employeeService;

    @Test
    void getAllEmployees() throws Exception {

        Employee e = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeService.getAllEmployees())
                .thenReturn(List.of(e));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].fullName")
                        .value("Nguyen Van A"));
    }

    @Test
    void getEmployeeById() throws Exception {

        Employee e = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeService.getById(1L))
                .thenReturn(e);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void createEmployee() throws Exception {

        Employee e = new Employee(1L,"Nguyen Van A","IT",1000.0);

        when(employeeService.addEmployee(any(Employee.class)))
                .thenReturn(e);

        String json="""
                {
                  "fullName":"Nguyen Van A",
                  "department":"IT",
                  "salary":1000
                }
                """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
    }

}