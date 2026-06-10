package com.vijay.studentresult.service;

import com.vijay.studentresult.dto.StudentDTO;
import com.vijay.studentresult.entity.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(StudentDTO studentDTO);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudent(Long id);
}
