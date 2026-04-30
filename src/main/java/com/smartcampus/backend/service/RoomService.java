package com.smartcampus.backend.service;

import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.dto.RoomResponseDTO;
import com.smartcampus.backend.entity.Building;
import com.smartcampus.backend.mapper.RoomMapper;
import com.smartcampus.backend.repository.BuildingRepository;
import com.smartcampus.backend.entity.Room;
import com.smartcampus.backend.repository.RoomRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final BuildingRepository buildingRepository;
    private final RoomMapper roomMapper;

    public RoomService(RoomRepository roomRepository, BuildingRepository buildingRepository,RoomMapper roomMapper){
        this.roomRepository=roomRepository;
        this.buildingRepository=buildingRepository;
        this.roomMapper=roomMapper;
    }

    public RoomResponseDTO createRoom(Room room){

        Room savedRoom= roomRepository.save(room);
        return roomMapper.toRoomResponseDTO(savedRoom);
    }

    public PagedResponse<RoomResponseDTO> getAllRooms(Pageable pageable){
        Page<RoomResponseDTO>roomPage=roomRepository.findAll(pageable)
                                    .map(roomMapper::toRoomResponseDTO);
       return new PagedResponse<>(
               roomPage.getContent(),
               roomPage.getNumber(),
               roomPage.getSize(),
               roomPage.getTotalElements(),
               roomPage.getTotalPages()
       );
    }

    public void deleteRoom(Long id){
        Room room=roomRepository.findById(id)
                        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"room not found"));
        roomRepository.deleteById(id);
    }

    public RoomResponseDTO addRoomToBuilding(Room room,Long buildingId){
        Building building=buildingRepository.findById(buildingId)
                         .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Building not found"));
        if(roomRepository.existsByNameAndBuilding(room.getName(),buildingId)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"room name already exists in the building");
        }
        room.setBuilding(building);
        building.getRooms().add(room);

        Room savedRoom= roomRepository.save(room);
        return roomMapper.toRoomResponseDTO(savedRoom);
    }

    public RoomResponseDTO updateRoom(Long roomId,Room updatedRoom){
        Room existingRoom=roomRepository.findById(roomId)
                         .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"room not found"));

        String targetName=existingRoom.getName();
        Long targetBuildingId=existingRoom.getBuilding()!= null ? existingRoom.getBuilding().getId() : null;

        if(updatedRoom.getName()!= null){
            targetName=updatedRoom.getName();
        }

        if(updatedRoom.getBuilding() != null && updatedRoom.getBuilding().getId() != null){
            Building building= buildingRepository.findById(updatedRoom.getBuilding().getId())
                    .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"building not found"));
            targetBuildingId=building.getId();
        }

        if(targetBuildingId != null){
            boolean nameChanged= !targetName.equals(existingRoom.getName());
            boolean buildingChanged= existingRoom.getBuilding() == null || !targetBuildingId.equals(existingRoom.getBuilding().getId());

            if((nameChanged || buildingChanged) && roomRepository.existsByNameAndBuilding(targetName,targetBuildingId)){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"room name already exists in the building");
            }
        }

        if(updatedRoom.getName()!= null) {
            existingRoom.setName(updatedRoom.getName());
        }
        if(updatedRoom.getBuilding()!= null && updatedRoom.getBuilding().getId()!= null){
            Building building=buildingRepository.findById(updatedRoom.getBuilding().getId())
                          .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"building not found"));
            Building oldBuilding=existingRoom.getBuilding();

            if(oldBuilding!=null){
                oldBuilding.getRooms().remove(existingRoom);
            }
            existingRoom.setBuilding(building);

            if(!building.getRooms().contains(existingRoom)){
                building.getRooms().add(existingRoom);
            }

        }

        Room savedRoom= roomRepository.save(existingRoom);
        return roomMapper.toRoomResponseDTO(savedRoom);
    }

    public RoomResponseDTO getRoomById(Long id){
        Room room= roomRepository.findById(id)
                         .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"room not found"));

        return roomMapper.toRoomResponseDTO(room);
    }


}
