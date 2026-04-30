package com.smartcampus.backend.repository;

import com.smartcampus.backend.entity.Building;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BuildingRepository extends JpaRepository<Building,Long> {

    boolean existsByName(String name);
}
