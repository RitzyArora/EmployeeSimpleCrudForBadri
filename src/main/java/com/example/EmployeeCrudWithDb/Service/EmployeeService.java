package com.example.EmployeeCrudWithDb.Service;

import com.example.EmployeeCrudWithDb.Entity.Employee;
import com.example.EmployeeCrudWithDb.Exception.ResourceNotFoundException;
import com.example.EmployeeCrudWithDb.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @PreAuthorize("hasRole('ADMIN')")
    public Employee addEmployee(Employee employee)
    {
        return employeeRepository.save(employee);
    }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<Employee> getAllEmployees()
    {
        return employeeRepository.findAll();
    }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public Employee getEmployeeById(Long id)
    {
        return employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found"));
    }
    @PreAuthorize("hasRole('ADMIN')")
    public Employee updateEmployee(Long id,Employee employee)
    {
        Employee emp=getEmployeeById(id);
        emp.setEmployeeName(employee.getEmployeeName());
        emp.setEmployeeEmail(employee.getEmployeeEmail());
        emp.setEmployeeDepartment(employee.getEmployeeDepartment());
        emp.setSalary(employee.getSalary());

        return employeeRepository.save(emp);
    }

//public Employee updateEmployee(Long id, EmployeeDTO emp)
//{
//    Employee employee=getEmployeeById(id);
//    employee.setEmployeeName(emp.getEmployeeName());
//    employee.setEmployeeEmail(emp.getEmployeeEmail());
//    employee.setEmployeeDepartment(emp.getEmployeeDepartment());
//    employee.setSalary(emp.getSalary());
//    return employeeRepository.save(employee);
//}


    @PreAuthorize("hasRole('ADMIN')")
    public void deleteEmployee(Long id)
    {
        employeeRepository.deleteById(id);
    }
}
