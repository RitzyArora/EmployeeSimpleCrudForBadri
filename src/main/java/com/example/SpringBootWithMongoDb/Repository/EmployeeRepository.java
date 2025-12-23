package com.example.SpringBootWithMongoDb.Repository;

import com.example.SpringBootWithMongoDb.Entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee,String> {
}
