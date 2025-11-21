package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.BuildingDto;

public interface BuildingService {

	public BuildingDto createBuilding(BuildingDto buildingDto, int hostelId);

	public BuildingDto getBuildingById(int id);

	public List<BuildingDto> getAllBuildings();

	public BuildingDto updateBuilding(int id, BuildingDto buildingDto);

	public String deleteBuilding(int id);

}
