package com.smartcampus.backend.service;

import com.smartcampus.backend.dto.BuildingResponseDTO;
import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.entity.Building;
import com.smartcampus.backend.mapper.BuildingMapper;
import com.smartcampus.backend.repository.BuildingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class BuildingService {

    private final BuildingRepository buildingRepository;
    private final BuildingMapper buildingMapper;

    public BuildingService(BuildingRepository buildingRepository,BuildingMapper buildingMapper){
        this.buildingRepository=buildingRepository;
        this.buildingMapper=buildingMapper;
    }

    public BuildingResponseDTO createBuilding(Building building){
        if(buildingRepository.existsByName(building.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"building name already exists");
        }

        Building savedBuilding= buildingRepository.save(building);
        return buildingMapper.toBuildingResponseDTO(savedBuilding);
    }

    public PagedResponse<BuildingResponseDTO> getAllBuildings(Pageable pageable){
       Page<BuildingResponseDTO>buildingPage=buildingRepository.findAll(pageable)
               .map(buildingMapper::toBuildingResponseDTO);

       return new PagedResponse<>(
               buildingPage.getContent(),
               buildingPage.getNumber(),
               buildingPage.getSize(),
               buildingPage.getTotalElements(),
               buildingPage.getTotalPages()
       );


    }

    public void deleteBuilding(Long id){
        Building building=buildingRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Building not found"));

        if(building.getRooms() != null && !building.getRooms().isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"cannot delete building because it still has rooms");
        }
        buildingRepository.deleteById(id);
    }

    public BuildingResponseDTO getBuildingById(Long id){
        Building building=buildingRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"building not found"));
        return buildingMapper.toBuildingResponseDTO(building);
    }

    public BuildingResponseDTO updateBuilding(Long id,Building updatedBuilding){
        Building existingBuilding=buildingRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"building not found"));
        if(updatedBuilding.getName()!=null){
            if(!updatedBuilding.getName().equals(existingBuilding.getName()) && buildingRepository.existsByName(updatedBuilding.getName())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"building name already exists");
            }
            existingBuilding.setName(updatedBuilding.getName());
        }
        Building savedBuilding=buildingRepository.save(existingBuilding);
        return buildingMapper.toBuildingResponseDTO(savedBuilding);
    }


}
