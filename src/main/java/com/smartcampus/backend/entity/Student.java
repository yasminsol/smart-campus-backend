package com.smartcampus.backend.entity;

import com.smartcampus.backend.entity.Course;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JsonIgnore
    private List<Course> courses=new ArrayList<>();

    @NotBlank(message = "name cannot be blank")
    @Size(max = 100, message = "name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "email cannot be blank")
    @Email(message = "email format is invalid")
    private String email;

    @NotBlank(message = "student number cannot be blank")
    @Size(max=50,message = "student number cannot exceed 50 characters")
    private String studentNum;

    public Student(){
    }

    public Student(String name,String email,String studentNum){
             this.name=name;
             this.email=email;
             this.studentNum=studentNum;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStudentNum(String studentNum) {
        this.studentNum = studentNum;
    }

    public void setCourses(List<Course> courses){
        this.courses=courses;
    }

    public List<Course> getCourses(){
        return courses;
    }
    public Long getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getStudentNum(){
        return studentNum;
    }


}
