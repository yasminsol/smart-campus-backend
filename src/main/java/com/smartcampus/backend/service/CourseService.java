package com.smartcampus.backend.service;

import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.entity.Course;
import com.smartcampus.backend.entity.Room;
import com.smartcampus.backend.mapper.CourseMapper;
import com.smartcampus.backend.mapper.StudentMapper;
import com.smartcampus.backend.repository.CourseRepository;
import com.smartcampus.backend.repository.RoomRepository;
import org.springframework.web.server.ResponseStatusException;
import com.smartcampus.backend.dto.CourseResponseDTO;
import com.smartcampus.backend.dto.StudentResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final RoomRepository roomRepository;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final StudentMapper studentMapper;

    public CourseService(RoomRepository roomRepository,CourseRepository courseRepository,CourseMapper courseMapper,StudentMapper studentMapper){
        this.courseRepository=courseRepository;
        this.roomRepository=roomRepository;
        this.courseMapper=courseMapper;
        this.studentMapper=studentMapper;
    }

    public CourseResponseDTO createCourse(Course course){

        if(courseRepository.existsByCode(course.getCode())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"course code already exists");
        }

         Course savedCourse=courseRepository.save(course);
         return courseMapper.toCourseResponseDTO(savedCourse);
    }

    public PagedResponse<CourseResponseDTO> getAllCourses(Pageable pageable){
      Page<CourseResponseDTO> coursePage =courseRepository.findAll(pageable)
              .map(courseMapper::toCourseResponseDTO);
      return new PagedResponse<>(
              coursePage.getContent(),
              coursePage.getNumber(),
              coursePage.getSize(),
              coursePage.getTotalElements(),
              coursePage.getTotalPages()
      );

    }

    public CourseResponseDTO getCourseById(Long id){
        Course course=courseRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));
        return courseMapper.toCourseResponseDTO(course);
    }

    public void deleteCourse(Long id){
        Course course=courseRepository.findById(id)
                        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));
        courseRepository.delete(course);
    }

    public CourseResponseDTO addCourseToRoom(Course course,Long roomId){
        Room room=roomRepository.findById(roomId)
                        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"room not found"));
        course.setRoom(room);
        room.getCourses().add(course);
        Course savedCourse=courseRepository.save(course);
        return courseMapper.toCourseResponseDTO(savedCourse);

    }

    public CourseResponseDTO updateCourse(Long courseId, Course updatedCourse){
        Course existingCourse=courseRepository.findById(courseId)
                        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));

        if(updatedCourse.getName()!=null){
            existingCourse.setName(updatedCourse.getName());
        }

        if(updatedCourse.getCode()!=null){
            if(!updatedCourse.getCode().equals(existingCourse.getCode()) && courseRepository.existsByCode(updatedCourse.getCode())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"course code already exists");
            }
            existingCourse.setCode(updatedCourse.getCode());
        }

        if(updatedCourse.getRoom()!=null && updatedCourse.getRoom().getId()!=null){
            Room newRoom=roomRepository.findById(updatedCourse.getRoom().getId())
                        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"room not found"));
            Room oldRoom=existingCourse.getRoom();
            if(oldRoom!=null){
                oldRoom.getCourses().remove(existingCourse);
            }

            existingCourse.setRoom(newRoom);

            if(!newRoom.getCourses().contains(existingCourse)){
                newRoom.getCourses().add(existingCourse);
            }

        }
        Course savedCourse=courseRepository.save(existingCourse);
        return courseMapper.toCourseResponseDTO(savedCourse);
    }

    public List<StudentResponseDTO> getStudentsOfCourse(Long courseId){
        Course course=courseRepository.findById(courseId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"course not found"));

        return course.getStudents()
                .stream()
                .map(studentMapper::toStudentResponseDTO)
                .toList();
    }


}
