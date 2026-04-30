package com.smartcampus.backend.dto;

public class StudentRequestDTO {

    private String name;
    private String email;
    private String studentNum;

    public StudentRequestDTO(){
    }

    public StudentRequestDTO(String name,String email,String studentNum){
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

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getStudentNum(){
        return studentNum;
    }
}
