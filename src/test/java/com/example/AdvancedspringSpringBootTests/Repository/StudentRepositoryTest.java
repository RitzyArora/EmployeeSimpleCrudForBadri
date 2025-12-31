package com.example.AdvancedspringSpringBootTests.Repository;

import com.example.AdvancedspringSpringBootTests.Entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace=AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class StudentRepositoryTest {
    @Autowired
    StudentRepository repo;
    @Test
    void testSave()
    {
        Student student=new Student();
        student.setName("Alexa");
       repo.save(student);
       assertEquals("Alexa",student.getName());
    }
}
