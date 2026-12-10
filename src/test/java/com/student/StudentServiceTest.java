
package com.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private final StudentService service = new StudentService();

    @Test
    void testAddStudent() {
        service.addStudent(
            new Student(1, "Harshini", "harshini@gmail.com")
        );

        assertEquals("Harshini",
            service.getStudent(1).getName());
    }

    @Test
    void testViewStudents() {
        service.addStudent(
            new Student(2, "Anu", "anu@gmail.com")
        );

        assertEquals(1, service.getAllStudents().size());
    }

    @Test
    void testUpdateStudent() {
        service.addStudent(
            new Student(3, "Ravi", "ravi@gmail.com")
        );

        service.updateStudent(3, "Rahul", "rahul@gmail.com");

        assertEquals("Rahul",
            service.getStudent(3).getName());
    }

    @Test
    void testDeleteStudent() {
        service.addStudent(
            new Student(4, "Asha", "asha@gmail.com")
        );

        service.deleteStudent(4);

        assertNull(service.getStudent(4));
    }
}
