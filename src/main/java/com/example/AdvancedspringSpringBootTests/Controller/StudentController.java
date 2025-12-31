package com.example.AdvancedspringSpringBootTests.Controller;

import com.example.AdvancedspringSpringBootTests.Entity.Student;
import com.example.AdvancedspringSpringBootTests.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentRepository repository;

    @GetMapping
    public List<Student> list()
    {
        return repository.findAll();
    }

    @PostMapping
    public Student create(@RequestBody Student student)
    {
        return repository.save(student);
    }
}
