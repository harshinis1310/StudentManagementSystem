
package com.student;

import java.util.*;

public class StudentService {

    private final Map<Integer, Student> students = new HashMap<>();

    // Add student
    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student already exists");
        }
        students.put(student.getId(), student);
    }

    // View all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // Search student
    public Student getStudent(int id) {
        return students.get(id);
    }

    // Update student
    public void updateStudent(int id, String name, String email) {
        Student student = students.get(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        student.setName(name);
        student.setEmail(email);
    }

    // Delete student
    public void deleteStudent(int id) {
        if (students.remove(id) == null) {
            throw new IllegalArgumentException("Student not found");
        }
    }
}
