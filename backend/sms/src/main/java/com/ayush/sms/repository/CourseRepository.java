package com.ayush.sms.repository;

import com.ayush.sms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Return all courses
    List<Course> findAll();

    // Find course by ID
    Optional<Course> findById(Long id);

    // Find course by name (exact match)
    Optional<Course> findByName(String name);

    // Find courses containing a name fragment
    List<Course> findByNameContaining(String nameFragment);
}