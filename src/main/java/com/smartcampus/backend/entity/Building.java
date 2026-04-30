package com.smartcampus.backend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;
import java.util.ArrayList;

@Entity
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "building")
    @JsonManagedReference
    private List<Room> rooms=new ArrayList<>();


    public Building(){
    }

    public Building(String name){
        this.name=name;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setRooms(List<Room> rooms){
        this.rooms=rooms;
    }



}
