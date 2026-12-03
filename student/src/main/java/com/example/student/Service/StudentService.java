package com.example.student.Service;


import com.example.student.Entity.Student;

import java.util.List;


public interface StudentService {

    Student saveStudent(Student student);
    List<Student> getAllStudent();
    Student getStudentById(Long id);
    void deleteStudentById(Long id);
    Student updateStudent(Long id,Student student);
    Student patchStudent(Long id, Student student);

}
