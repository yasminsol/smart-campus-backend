package com.smartcampus.backend.controller;

import com.smartcampus.backend.dto.BuildingResponseDTO;
import com.smartcampus.backend.dto.PagedResponse;
import com.smartcampus.backend.entity.Building;
import com.smartcampus.backend.service.BuildingService;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/buildings")
public class BuildingController {

    private final BuildingService buildingService;

   public BuildingController(BuildingService buildingService){
       this.buildingService=buildingService;
   }

   @PostMapping
    public BuildingResponseDTO createBuilding(@RequestBody  Building building){
       return buildingService.createBuilding(building);
   }

   @GetMapping
    public PagedResponse<BuildingResponseDTO> getAllBuildings(@PageableDefault(size = 5, sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
       return buildingService.getAllBuildings(pageable);
   }

   @DeleteMapping("/{id}")
    public void deleteBuilding(@PathVariable Long id){
       buildingService.deleteBuilding(id);
   }

   @GetMapping("/{id}")
   public BuildingResponseDTO getBuildingById(@PathVariable Long id){
       return buildingService.getBuildingById(id);
   }

   @PutMapping("/{id}")
   public BuildingResponseDTO updateBuilding(@PathVariable Long id,@RequestBody Building updatedBuilding){
       return buildingService.updateBuilding(id,updatedBuilding);
   }

}
