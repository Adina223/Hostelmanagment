package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.FloorDto;

public interface FloorService {

	public FloorDto createFloor(FloorDto floorDto, int buildingId);

	public FloorDto getFloorById(int id);

	public List<FloorDto> getAllFloors();

	public FloorDto updateFloor(int id, FloorDto floorDto);

	public String deleteFloor(int id);

}
