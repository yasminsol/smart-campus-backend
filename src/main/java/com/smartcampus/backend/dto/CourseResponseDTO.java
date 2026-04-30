package com.smartcampus.backend.dto;

public class CourseResponseDTO {

    private Long id;
    private String name;
    private String code;

    public CourseResponseDTO(){
    }

    public CourseResponseDTO(Long id,String name,String code){
        this.id=id;
        this.name=name;
        this.code=code;
    }

    public Long getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode(){
        return code;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }
}
