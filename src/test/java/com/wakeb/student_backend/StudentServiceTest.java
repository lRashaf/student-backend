package com.wakeb.student_backend;

import com.wakeb.student_backend.entity.Student;
import com.wakeb.student_backend.repository.StudentRepository;
import com.wakeb.student_backend.service.StudentService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {

    @Test
    void testAddStudent() {

        StudentRepository repo = mock(StudentRepository.class);
        StudentService service = new StudentService(repo);

        Student s = new Student(null, "Rasha", 22, "rasha@example.com");
        when(repo.save(any(Student.class))).thenReturn(new Student(1, "Rasha", 22, "rasha@example.com"));

        Student saved = service.addStudent(s);

        assertNotNull(saved.getId());
        assertEquals("Rasha", saved.getName());
        verify(repo, times(1)).save(any(Student.class));
    }

    @Test
    void testGetAllStudents() {
        StudentRepository repo = mock(StudentRepository.class);
        StudentService service = new StudentService(repo);

        when(repo.findAll()).thenReturn(List.of(
                new Student(1, "Rasha", 22, "rasha@example.com"),
                new Student(2, "Ali", 24, "ali@example.com")
        ));

        List<Student> students = service.getAllStudents();

        assertEquals(2, students.size());
        assertEquals("Ali", students.get(1).getName());
        verify(repo, times(1)).findAll();
    }
}