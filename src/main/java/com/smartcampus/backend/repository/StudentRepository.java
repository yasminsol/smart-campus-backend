package com.smartcampus.backend.repository;

import com.smartcampus.backend.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long>{

    boolean existsByEmail(String email);

    boolean existsByStudentNum(String studentNum);

    Optional <Student> findByEmail(String email);

    Optional<Student> findByStudentNum(String studentNum);

    Page<Student> findByNameContainingIgnoreCase(String name,Pageable pageable);

    Page<Student> findByEmailContainingIgnoreCase(String email,Pageable pageable);

    Page<Student> findByNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email, Pageable pageable);

}
