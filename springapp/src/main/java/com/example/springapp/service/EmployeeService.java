package com.example.springapp.service;

import java.util.List;

import com.example.springapp.dto.EmployeeDto;


public interface EmployeeService {
        EmployeeDto createEmployee(EmployeeDto employeeDto);

        EmployeeDto getEmployeeById(Long employeeID);

        List<EmployeeDto> getAllEmployees();

        EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee);

        void deleteEmployee(Long employeeId);

}
