package com.college;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private final StudentService service = new StudentService();

    // RT01: Test adding a valid student
    @Test
    void testAddStudent() {
        assertTrue(service.addStudent(101, "Arun"));
    }

    // RT02: Test retrieving a student by ID
    @Test
    void testGetStudentName() {
        service.addStudent(101, "Arun");

        assertEquals("Arun", service.getStudentName(101));
    }

    // RT03: Test retrieving an invalid student ID
    @Test
    void testInvalidStudent() {
        assertNull(service.getStudentName(999));
    }

    // RT04: Test duplicate student ID
    @Test
    void testDuplicateStudent() {
        service.addStudent(101, "Arun");

        assertFalse(service.addStudent(101, "Kumar"));
    }

    // RT05: Test empty student name
    @Test
    void testEmptyStudentName() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addStudent(102, ""));
    }

    // RT06: Test retrieving all students
    @Test
    void testGetAllStudents() {
        service.addStudent(101, "Arun");
        service.addStudent(102, "Kumar");

        assertEquals(2, service.getAllStudents().size());
    }
}
