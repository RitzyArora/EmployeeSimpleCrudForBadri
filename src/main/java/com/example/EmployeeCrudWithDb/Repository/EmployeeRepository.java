package com.example.EmployeeCrudWithDb.Repository;

import com.example.EmployeeCrudWithDb.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

}
