package com.ayush.sms.repository;

import com.ayush.sms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Return all students
    List<Student> findAll();

    // Find student by ID
    Optional<Student> findById(Long id);

    // Find students by first name (partial match)
    List<Student> findByFirstNameContaining(String firstName);

    // Find students by last name (partial match)
    List<Student> findByLastNameContaining(String lastName);

    // Find student by email
    Optional<Student> findByEmail(String email);
}