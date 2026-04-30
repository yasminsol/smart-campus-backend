package com.smartcampus.backend.entity;

import com.smartcampus.backend.entity.Student;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;

    @ManyToOne
    @JoinColumn(name="room_id")
    @JsonBackReference
    private Room room;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students=new ArrayList<>();

    private String name;

    public Course(){
    }

    public Course(String name,String code,Room room){
        this.name=name;
        this.code=code;
        this.room=room;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getCode(){
        return code;
    }

    public Room getRoom(){
        return room;
    }

    public List<Student> getStudents(){
        return students;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setRoom(Room room){
        this.room=room;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
