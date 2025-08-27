package com.example.springapp.mapper;

import com.example.springapp.dto.EmployeeDto;
import com.example.springapp.entity.Employee;

public class EmployeeMapper {
    // used when sending data to the client
        public static EmployeeDto mapToEmployeeDto(Employee employee)
        {
            return new EmployeeDto(employee.getId(),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail()
            );
        }
        // used when receiving data from the client
        public static Employee mapToEmployee(EmployeeDto employeeDto)
        {
            return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail());
        }
}
// DTO classes are used to interact with API's  and also avoid 
// exposing sensitive fields from the entity directly.and if future changes 
// no need to change entity or data schema just adjust the dto and mapper.