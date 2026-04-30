package com.smartcampus.backend.dto;


import com.smartcampus.backend.entity.Student;

public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String studentNum;

    public StudentResponseDTO(){
    }

    public StudentResponseDTO(Long id,String name,String email,String studentNum){
        this.id=id;
        this.name=name;
        this.email=email;
        this.studentNum=studentNum;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getStudentNum(){
        return studentNum;
    }

    public void setId(Long id) {
        this.id = id;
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
}
