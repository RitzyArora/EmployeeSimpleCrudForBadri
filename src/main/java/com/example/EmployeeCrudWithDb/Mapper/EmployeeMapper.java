package com.example.EmployeeCrudWithDb.Mapper;

import com.example.EmployeeCrudWithDb.Entity.Employee;
import com.example.EmployeeCrudWithDb.dto.EmployeeDTO;

public class EmployeeMapper {
    public static EmployeeDTO toDTO(Employee employee)
    {
        return new EmployeeDTO(
                employee.getEmployeeName(),
                employee.getEmployeeEmail(),
                employee.getEmployeeDepartment(),
                employee.getSalary()
        );
    }

    public static Employee toEntity(EmployeeDTO emp)
    {
        Employee employee=new Employee();
        employee.setEmployeeName(emp.getEmployeeName());
        employee.setEmployeeEmail(emp.getEmployeeEmail());
        employee.setEmployeeDepartment(emp.getEmployeeDepartment());
        employee.setSalary(emp.getSalary());
        return employee;
    }
}
