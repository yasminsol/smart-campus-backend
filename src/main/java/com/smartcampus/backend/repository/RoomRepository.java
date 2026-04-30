package com.smartcampus.backend.repository;

import com.smartcampus.backend.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room,Long> {

    boolean existsByNameAndBuilding(String name,Long buildingId);
}
