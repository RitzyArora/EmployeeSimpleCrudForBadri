package com.example.AdvancedspringSpringBootTests;

import com.example.AdvancedspringSpringBootTests.Entity.Student;
import com.example.AdvancedspringSpringBootTests.Repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class AdvancedspringSpringBootTestsApplicationTests {
@Autowired
    StudentRepository repo;

	@Test
	void contextLoads() {
	}
    @Test
    void testFull()
    {
        Student student=new Student();
        student.setName("abc");
        repo.save(student);
    }

}
