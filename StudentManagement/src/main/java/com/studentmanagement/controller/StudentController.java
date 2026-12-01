
package com.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.studentmanagement.entity.Student;
import com.studentmanagement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST API
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // GET API
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
