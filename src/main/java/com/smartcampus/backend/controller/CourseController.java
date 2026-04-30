package com.smartcampus.backend.controller;

import com.smartcampus.backend.dto.CourseResponseDTO;
import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.dto.StudentResponseDTO;
import com.smartcampus.backend.entity.Course;
import com.smartcampus.backend.entity.Student;
import com.smartcampus.backend.service.CourseService;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService ){
        this.courseService=courseService;
    }

    @PostMapping
    public CourseResponseDTO createCourse(@RequestBody Course course){
        return courseService.createCourse(course);
    }

    @PostMapping("/room/{roomId}")
    public CourseResponseDTO addCourseToRoom(@RequestBody Course course,@PathVariable Long roomId){
        return courseService.addCourseToRoom(course,roomId);
    }

    @GetMapping
    public PagedResponse<CourseResponseDTO> getAllCourses(@PageableDefault(size = 5, sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
        return courseService.getAllCourses(pageable);
    }

    @GetMapping("/{id}")
    public CourseResponseDTO getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }

    @PutMapping("/{courseId}")
    public CourseResponseDTO updateCourse(@PathVariable Long courseId,@RequestBody Course updatedCourse){
        return courseService.updateCourse(courseId,updatedCourse);
    }

    @GetMapping("/{courseId}/students")
    public List<StudentResponseDTO> getStudentsOfCourse(@PathVariable Long courseId){
        return courseService.getStudentsOfCourse(courseId);
    }
}
