package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BuildingDto;
import com.example.demo.entity.Building;
import com.example.demo.entity.Hostel;
import com.example.demo.repository.BuildingRepository;
import com.example.demo.repository.HostelRepository;
import com.example.demo.service.BuildingService;

@Service
public class BuildingServiceImpl implements BuildingService {

	@Autowired
	BuildingRepository buildingRepository;

	@Autowired
	HostelRepository hostelRepository;

	@Override
	public BuildingDto createBuilding(BuildingDto dto, int hostelId) {

		Hostel hostel = hostelRepository.findById(hostelId).orElseThrow(() -> new RuntimeException("NOT ADD"));

		Building building = new Building();
		building.setName(dto.getName());
		building.setWarden(dto.getWarden());
		building.setFloor(dto.getFloor());
		building.setHostel(hostel);

		Building saved = buildingRepository.save(building);
		// Convert to DTO for response
		BuildingDto response = new BuildingDto();
		response.setId(saved.getId());
		response.setName(saved.getName());
		response.setWarden(saved.getWarden());
		response.setFloor(saved.getFloor());

		return response;
	}

	@Override
	public BuildingDto getBuildingById(int id) {

		Building building = buildingRepository.findById(id).get(); // .get(); //add
		// .orElseThrow(() -> new RuntimeException("Building not found"));

		BuildingDto dto = new BuildingDto();

		dto.setId(building.getId());
		dto.setName(building.getName());
		dto.setWarden(building.getWarden());
		dto.setFloor(building.getFloor());

		return dto;
	}

	@Override
	public List<BuildingDto> getAllBuildings() {

		List<Building> buildings = buildingRepository.findAll();
		List<BuildingDto> dtos = new ArrayList<>();

		for (Building building : buildings) {
			BuildingDto dto = new BuildingDto();

			dto.setId(building.getId());
			dto.setName(building.getName());
			dto.setWarden(building.getWarden());
			dto.setFloor(building.getFloor());

			dtos.add(dto);
		}
		return dtos;
	}

	@Override
	public BuildingDto updateBuilding(int id, BuildingDto dto) {

		Building building = buildingRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Building not found"));

		building.setName(dto.getName());
		building.setWarden(dto.getWarden());
		building.setFloor(dto.getFloor());

		Building updated = buildingRepository.save(building);

		BuildingDto response = new BuildingDto();
		response.setId(updated.getId());
		response.setName(updated.getName());
		response.setWarden(updated.getWarden());
		response.setFloor(updated.getFloor());

		return response;
	}

	@Override
	public String deleteBuilding(int id) {

		Building building = buildingRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Building not found"));

		buildingRepository.delete(building);

		return "building deleted";
	}

}
