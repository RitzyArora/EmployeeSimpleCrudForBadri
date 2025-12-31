package com.example.AdvancedspringSpringBootTests.Repository;

import com.example.AdvancedspringSpringBootTests.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
