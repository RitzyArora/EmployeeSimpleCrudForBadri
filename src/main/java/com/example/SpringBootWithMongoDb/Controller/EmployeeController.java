package com.example.SpringBootWithMongoDb.Controller;

import com.example.SpringBootWithMongoDb.Entity.Employee;
import com.example.SpringBootWithMongoDb.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepository repository;

//create

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        repository.save(employee);
        return ResponseEntity
                .status(HttpStatus.CREATED).body(employee);
    }

    //getAll
    @GetMapping
    public List<Employee> getAllEmployees() {
        return repository.findAll();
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
    public Employee getEmployeeById(@PathVariable String id) {
        return repository.findById(id).orElseThrow();
    }

    //update
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable String id, @RequestBody Employee employee) {
        Employee emp = getEmployeeById(id);
        emp.setEmployeeName(employee.getEmployeeName());
        emp.setEmployeeEmail(employee.getEmployeeEmail());
        emp.setEmployeeDepartment(employee.getEmployeeDepartment());
        emp.setSalary(employee.getSalary());

        return repository.save(emp);
    }

    //Delete

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable String id) {
        repository.deleteById(id);
        return "Employee Deleted Successfully!!";
    }
}
