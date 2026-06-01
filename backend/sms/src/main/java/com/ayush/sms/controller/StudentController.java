package com.ayush.sms.controller;

import com.ayush.sms.model.Student;
import com.ayush.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentService.updateStudent(id, studentDetails);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    @GetMapping("/searchByFirstName")
    public List<Student> searchByFirstName(@RequestParam String firstName) {
        return studentService.getStudentsByFirstName(firstName);
    }

    @GetMapping("/searchByLastName")
    public List<Student> searchByLastName(@RequestParam String lastName) {
        return studentService.getStudentsByLastName(lastName);
    }

    @GetMapping("/byEmail")
    public Student getByEmail(@RequestParam String email) {
        return studentService.getStudentByEmail(email);
    }
}