package com.smartcampus.backend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "building_id")
    @JsonBackReference
    private Building building;

    @OneToMany(mappedBy = "room",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Course> courses;


    public Room(){
    }

    public Room(String name,Building building){
        this.name=name;
        this.building=building;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public Building getBuilding(){
        return building;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setBuilding(Building building){
        this.building=building;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}
