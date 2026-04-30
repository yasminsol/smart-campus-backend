package com.smartcampus.backend.service;

import com.smartcampus.backend.dto.CourseResponseDTO;
import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.mapper.CourseMapper;
import com.smartcampus.backend.mapper.StudentMapper;
import com.smartcampus.backend.repository.StudentRepository;
import com.smartcampus.backend.repository.CourseRepository;
import com.smartcampus.backend.entity.Student;
import com.smartcampus.backend.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.smartcampus.backend.dto.StudentResponseDTO;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;
    private final CourseMapper courseMapper;

    public StudentService(StudentRepository studentRepository,CourseRepository courseRepository,StudentMapper studentMapper,CourseMapper courseMapper){
        this.studentRepository=studentRepository;
        this.courseRepository=courseRepository;
        this.studentMapper=studentMapper;
        this.courseMapper=courseMapper;
    }

    public StudentResponseDTO createStudent(Student student){
        if(studentRepository.existsByStudentNum(student.getStudentNum())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"student number already exists");
        }

        if(studentRepository.existsByEmail(student.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"email already exists");
        }

        Student savedStudent=studentRepository.save(student);
        return studentMapper.toStudentResponseDTO(savedStudent);
    }

    public PagedResponse<StudentResponseDTO> getAllStudents(String name,String email,Pageable pageable){

        Page<Student> studentPage;

        if(name!=null && !name.isBlank() && email!=null && !email.isBlank()){
            studentPage=studentRepository.findByNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name,email,pageable);

        } else if (name!=null && !name.isBlank()) {
            studentPage=studentRepository.findByNameContainingIgnoreCase(name, pageable);

        } else if (email!=null && !email.isBlank()) {
            studentPage=studentRepository.findByEmailContainingIgnoreCase(email, pageable);

        } else{
            studentPage=studentRepository.findAll(pageable);
        }

        Page<StudentResponseDTO> studentPageDto=studentPage.map(studentMapper::toStudentResponseDTO);
        return new PagedResponse<>(
                studentPageDto.getContent(),
                studentPageDto.getNumber(),
                studentPageDto.getSize(),
                studentPageDto.getTotalElements(),
                studentPageDto.getTotalPages()
        );



        /*Page<StudentResponseDTO> studentPage=studentRepository.findAll(pageable)
                .map(studentMapper::toStudentResponseDTO);

        return new PagedResponse<>(
                studentPage.getContent(),
                studentPage.getNumber(),
                studentPage.getSize(),
                studentPage.getTotalElements(),
                studentPage.getTotalPages()
        );*/



    }

    public StudentResponseDTO getStudentById(Long id){

        Student student= studentRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));
        return studentMapper.toStudentResponseDTO(student);
    }

    public StudentResponseDTO updateStudent(Long id,Student updatedStudent){
        Student existingStudent=studentRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));
        if(updatedStudent.getName()!=null){
            existingStudent.setName(updatedStudent.getName());
        }
        if(updatedStudent.getStudentNum()!=null){
            if(!updatedStudent.getStudentNum().equals(existingStudent.getStudentNum()) && studentRepository.existsByStudentNum(updatedStudent.getStudentNum())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"student number already exists");
            }
            existingStudent.setStudentNum(updatedStudent.getStudentNum());
        }
        if(updatedStudent.getEmail()!=null){
            if(!updatedStudent.getEmail().equals(existingStudent.getEmail()) && studentRepository.existsByEmail(updatedStudent.getEmail())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"email already exists");
            }
            existingStudent.setEmail(updatedStudent.getEmail());
        }

        Student savedStudent=studentRepository.save(existingStudent);
        return studentMapper.toStudentResponseDTO(savedStudent);
    }

    public void deleteStudent(Long id){
        Student student=studentRepository.findById(id)
                        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));

        studentRepository.delete(student);
    }

    public StudentResponseDTO addStudentToCourse(Long studentId,Long courseId){
        Course course=courseRepository.findById(courseId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));
        Student student=studentRepository.findById(studentId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));

        if(!course.getStudents().contains(student)){
            course.getStudents().add(student);
        }
        if(!student.getCourses().contains(course)){
            student.getCourses().add(course);
        }
        Student savedStudent= studentRepository.save(student);
        return studentMapper.toStudentResponseDTO(savedStudent);

    }

    public StudentResponseDTO removeStudentFromCourse(Long studentId,Long courseId){
        Course course=courseRepository.findById(courseId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));

        Student student=studentRepository.findById(studentId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));

        student.getCourses().remove(course);
        course.getStudents().remove(student);

        Student savedStudent= studentRepository.save(student);
        return studentMapper.toStudentResponseDTO(savedStudent);
    }

    public List<CourseResponseDTO> getCoursesOfStudent(Long studentId){
        Student student=studentRepository.findById(studentId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));

        return student.getCourses()
                .stream()
                .map(courseMapper::toCourseResponseDTO)
                .toList();
    }


}
