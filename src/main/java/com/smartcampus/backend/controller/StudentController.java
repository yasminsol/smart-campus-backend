package com.smartcampus.backend.controller;

import com.smartcampus.backend.dto.CourseResponseDTO;
import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.dto.StudentResponseDTO;
import com.smartcampus.backend.entity.Course;
import com.smartcampus.backend.service.StudentService;
import com.smartcampus.backend.entity.Student;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public StudentResponseDTO createStudent(@Valid @RequestBody Student student){
        return studentService.createStudent(student);
    }

    @GetMapping
    public PagedResponse<StudentResponseDTO> getAllStudents(@RequestParam(required = false) String name,@RequestParam(required = false) String email,@PageableDefault(size = 5, sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
        return studentService.getAllStudents(name,email,pageable);
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable Long id,@RequestBody Student updatedStudent){
        return studentService.updateStudent(id,updatedStudent);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public StudentResponseDTO addStudentToCourse(@PathVariable Long studentId,@PathVariable Long courseId){
        return studentService.addStudentToCourse(studentId,courseId);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public StudentResponseDTO removeStudentFromCourse(@PathVariable Long studentId,@PathVariable Long courseId){
        return studentService.removeStudentFromCourse(studentId,courseId);
    }

    @GetMapping("/{studentId}/courses")
    public List<CourseResponseDTO> getCoursesOfStudent(@PathVariable Long studentId){
        return studentService.getCoursesOfStudent(studentId);
    }

}
