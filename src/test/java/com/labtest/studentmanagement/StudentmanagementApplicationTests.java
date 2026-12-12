package com.labtest.studentmanagement;

import com.labtest.studentmanagement.entity.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentmanagementApplicationTests {

    @Test
    void testStudentDetails() {
        Student student = new Student(
                "John",
                "john@example.com",
                "IT"
        );

        assertEquals("John", student.getName());
        assertEquals("john@example.com", student.getEmail());
        assertEquals("IT", student.getCourse());
    }
}