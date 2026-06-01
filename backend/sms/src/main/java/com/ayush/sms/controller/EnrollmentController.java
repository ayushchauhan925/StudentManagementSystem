package com.ayush.sms.controller;

import com.ayush.sms.model.Enrollment;
import com.ayush.sms.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @PostMapping
    public Enrollment createEnrollment(@RequestParam Long studentId,
                                       @RequestParam Long courseId,
                                       @RequestParam(required = false) LocalDate enrollmentDate) {
        return enrollmentService.createEnrollment(studentId, courseId, enrollmentDate);
    }

    @PutMapping("/{id}")
    public Enrollment updateEnrollment(@PathVariable Long id,
                                       @RequestParam(required = false) String grade) {
        return enrollmentService.updateEnrollment(id, grade);
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "Enrollment deleted successfully";
    }

    @GetMapping("/byStudent/{studentId}")
    public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudentId(studentId);
    }

    @GetMapping("/byCourse/{courseId}")
    public List<Enrollment> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourseId(courseId);
    }

    @GetMapping("/byStudentAndCourse")
    public Enrollment getEnrollmentByStudentAndCourse(@RequestParam Long studentId,
                                                      @RequestParam Long courseId) {
        return enrollmentService.getEnrollmentByStudentAndCourse(studentId, courseId);
    }
}