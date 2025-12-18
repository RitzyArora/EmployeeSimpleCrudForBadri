package com.example.EmployeeCrudWithDb.Controller;

import com.example.EmployeeCrudWithDb.Entity.Employee;
import com.example.EmployeeCrudWithDb.Mapper.EmployeeMapper;
import com.example.EmployeeCrudWithDb.Service.EmployeeService;
import com.example.EmployeeCrudWithDb.dto.EmployeeDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
@Autowired
    private EmployeeService employeeService;

//create
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee)
    {
        return employeeService.addEmployee(employee);
    }

    //getAll
    @GetMapping
    public List<Employee> getAllEmployees()
    {
        return employeeService.getAllEmployees();
    }


    //for DTO with mapper class
//    @PostMapping
//    public EmployeeDTO createEmployee(@Valid @RequestBody EmployeeDTO dto)
//    {
//        Employee savedEmp=employeeService.addEmployee(EmployeeMapper.toEntity(dto));
//        return EmployeeMapper.toDTO(savedEmp);
//    }
//
//    @GetMapping
//    public List<EmployeeDTO> getAllEmployees()
//    {
//        return employeeService.getAllEmployees().stream().map(EmployeeMapper::toDTO).toList();
//    }

    //getById

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id)
    {
        return employeeService.getEmployeeById(id);
    }
    //update
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee employee)
    {
        return employeeService.updateEmployee(id,employee);
    }

    //Delete

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id)
    {
        employeeService.deleteEmployee(id);
        return "Employee Deleted Successfully!!";
    }
}
