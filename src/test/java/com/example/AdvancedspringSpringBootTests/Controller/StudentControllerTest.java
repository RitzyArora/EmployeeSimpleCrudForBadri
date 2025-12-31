package com.example.AdvancedspringSpringBootTests.Controller;

import com.example.AdvancedspringSpringBootTests.Repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    StudentRepository repo;
    @Test
    void testGetStudents()throws Exception{
        mockMvc.perform(get("/students")).andExpect(status().isOk());
    }
}
