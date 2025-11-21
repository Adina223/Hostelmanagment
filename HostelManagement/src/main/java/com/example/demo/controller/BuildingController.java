package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BuildingDto;
import com.example.demo.service.BuildingService;

@RequestMapping("/api/building")
@RestController
public class BuildingController {

	@Autowired
	BuildingService buildingServicel;

	@PostMapping("/add")
	public String saveBuilding(@RequestBody BuildingDto buildingDto, @PathVariable int hostelId)

	{
		buildingServicel.createBuilding(buildingDto, hostelId);

		return "Building added ";

	}

	@GetMapping("/get/{id}")
	public BuildingDto getBuildingById(@PathVariable int id) {

		return buildingServicel.getBuildingById(id);
	}

	@GetMapping("/get")
	public List<BuildingDto> getAllBuildings() {

		return buildingServicel.getAllBuildings();
	}

	@PutMapping("/{id}")
	public BuildingDto updateBuilding(@PathVariable int id, @RequestBody BuildingDto buildingDto) {

		return buildingServicel.updateBuilding(id, buildingDto);
			
	}

	@DeleteMapping("/delete/{id}")
	public String deleteBuilding(@PathVariable int id) {

		buildingServicel.deleteBuilding(id);
		return "building delete";

	}
}
