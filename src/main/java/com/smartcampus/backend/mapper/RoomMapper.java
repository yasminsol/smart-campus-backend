package com.smartcampus.backend.mapper;

import com.smartcampus.backend.dto.RoomResponseDTO;
import com.smartcampus.backend.entity.Room;

import org.springframework.stereotype.Component;

@Component
public class RoomMapper {

    public RoomResponseDTO toRoomResponseDTO(Room room){
        return new RoomResponseDTO(
                room.getId(),
                room.getName()
        );
    }

}
