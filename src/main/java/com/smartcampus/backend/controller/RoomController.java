package com.smartcampus.backend.controller;

import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.dto.RoomResponseDTO;
import com.smartcampus.backend.service.RoomService;
import com.smartcampus.backend.entity.Room;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService=roomService;
    }

    @PostMapping
    public RoomResponseDTO createRoom(@RequestBody Room room){
        return roomService.createRoom(room);
    }

    @PostMapping("/building/{buildingId}")
    public RoomResponseDTO addRoomToBuilding(@RequestBody Room room, @PathVariable Long buildingId){
        return roomService.addRoomToBuilding(room,buildingId);
    }

    @GetMapping
    public PagedResponse<RoomResponseDTO> getAllRooms(@PageableDefault(size = 5, sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
        return roomService.getAllRooms(pageable);
    }

    @GetMapping("/{id}")
    public RoomResponseDTO getRoomById(@PathVariable Long id){
        return roomService.getRoomById(id);
    }


    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id){
        roomService.deleteRoom(id);
    }

    @PutMapping("/{roomId}")
    public RoomResponseDTO updateRoom(@PathVariable Long roomId,@RequestBody Room updatedRoom){
        return roomService.updateRoom(roomId,updatedRoom);
    }

}
