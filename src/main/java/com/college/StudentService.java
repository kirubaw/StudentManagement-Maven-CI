package com.college;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService {

    private final Map<Integer, String> students = new HashMap<>();

    // Add a new student
    public boolean addStudent(int id, String name) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive"
            );
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty"
            );
        }

        if (students.containsKey(id)) {
            return false;
        }

        students.put(id, name);
        return true;
    }

    // Retrieve student name using ID
    public String getStudentName(int id) {
        return students.get(id);
    }

    // Delete student using ID
    public boolean deleteStudent(int id) {
        return students.remove(id) != null;
    }

    // Retrieve all student records
    public List<String> getAllStudents() {
        List<String> result = new ArrayList<>();

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            result.add(entry.getKey() + " - " + entry.getValue());
        }

        return result;
    }

    // Return total number of students
    public int getStudentCount() {
        return students.size();
    }
}

