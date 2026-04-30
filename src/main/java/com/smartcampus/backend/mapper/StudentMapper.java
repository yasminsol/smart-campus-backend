package com.smartcampus.backend.mapper;

import org.springframework.stereotype.Component;
import com.smartcampus.backend.entity.Student;
import com.smartcampus.backend.dto.StudentResponseDTO;

@Component
public class StudentMapper {

    public StudentResponseDTO toStudentResponseDTO(Student student){
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getStudentNum()
        );
    }
}
