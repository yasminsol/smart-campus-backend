package com.smartcampus.backend.mapper;

import com.smartcampus.backend.entity.Course;
import com.smartcampus.backend.dto.CourseResponseDTO;

import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseResponseDTO toCourseResponseDTO(Course course){
        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getCode()
        );
    }

}
