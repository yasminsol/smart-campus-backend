package com.smartcampus.backend.repository;

import com.smartcampus.backend.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CourseRepository extends JpaRepository<Course,Long> {

    boolean existsByCode(String code);
}
