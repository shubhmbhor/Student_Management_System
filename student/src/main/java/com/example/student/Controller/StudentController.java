package com.example.student.Controller;


import com.example.student.Entity.Student;
import com.example.student.Repository.StudentRepository;
import com.example.student.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping("/hello")
    public List<Student> sayHello()
    {
        return studentService.getAllStudent();
    }

    //Get student by id

    @GetMapping("/{id}")
    public Student getbyId(@PathVariable Long id)
    {
        return studentService.getStudentById(id);
    }

    @PostMapping("/saveStudent")
    public Student postMap(@RequestBody Student s)
    {
        return studentService.saveStudent(s);
    }


    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id , @RequestBody Student student)
    {
        return studentService.updateStudent(id,student);
    }

    @PatchMapping("/{id}")
    public Student patchStudent(@PathVariable Long id, @RequestBody Student student)
    {
        return studentService.patchStudent(id,student);
    }


    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id)
    {
        studentService.deleteStudentById(id);
        return "Student with id "+id + "deleted";
    }

}
