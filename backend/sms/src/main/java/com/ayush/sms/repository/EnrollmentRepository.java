package com.ayush.sms.repository;

import com.ayush.sms.model.Enrollment;
import com.ayush.sms.model.Student;
import com.ayush.sms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Return all enrollments
    List<Enrollment> findAll();

    // Find enrollment by ID
    Optional<Enrollment> findById(Long id);

    // Find enrollments by Student entity
    List<Enrollment> findByStudent(Student student);

    // Find enrollments by Course entity
    List<Enrollment> findByCourse(Course course);

    // Find enrollments by Student ID
    List<Enrollment> findByStudentId(Long studentId);

    // Find enrollments by Course ID
    List<Enrollment> findByCourseId(Long courseId);

    // Find enrollment by Student and Course entities
    Optional<Enrollment> findByStudentAndCourse(Student student, Course course);

    // Find enrollment by Student ID and Course ID
    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);
}