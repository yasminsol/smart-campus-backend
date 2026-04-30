package com.smartcampus.backend.mapper;

import com.smartcampus.backend.entity.Building;
import com.smartcampus.backend.dto.BuildingResponseDTO;

import org.springframework.stereotype.Component;

@Component
public class BuildingMapper {

    public BuildingResponseDTO toBuildingResponseDTO(Building building){
        return new BuildingResponseDTO(
                building.getId(),
                building.getName()
        );
    }
}
