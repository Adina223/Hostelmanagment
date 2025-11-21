package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.FloorDto;
import com.example.demo.entity.Building;
import com.example.demo.entity.Floor;
import com.example.demo.repository.BuildingRepository;
import com.example.demo.repository.FloorRepository;
import com.example.demo.service.FloorService;

@Service
public class FloorServiceImpl implements FloorService {

	@Autowired
	BuildingRepository buildingRepository;

	@Autowired
	FloorRepository floorRepository;

	public FloorDto createFloor(FloorDto dto, int buildingId) {

		Building building = buildingRepository.findById(buildingId)
				.orElseThrow(() -> new RuntimeException("Building not found"));

		Floor floor = new Floor();
		floor.setFloore_no(dto.getFloore_no());
		floor.setNo_Rooms(dto.getNo_Rooms());
		floor.setBuilding(building);

		Floor saved = floorRepository.save(floor);

		FloorDto response = new FloorDto();
		response.setId(saved.getId());
		response.setFloore_no(saved.getFloore_no());
		response.setNo_Rooms(saved.getNo_Rooms());

		return response;
	}

	@Override
	public FloorDto getFloorById(int id) {

		Floor floor = floorRepository.findById(id).orElseThrow(() -> new RuntimeException("Floor not found"));

		FloorDto dto = new FloorDto();
		dto.setId(floor.getId());
		dto.setFloore_no(floor.getFloore_no());
		dto.setNo_Rooms(floor.getNo_Rooms());

		return dto;
	}

	 @Override
	    public List<FloorDto> getAllFloors() {

	        List<Floor> floors = floorRepository.findAll();
	        List<FloorDto> dtos = new ArrayList<FloorDto>();

	        for (Floor floor : floors) {
	            FloorDto dto = new FloorDto();
	            dto.setId(floor.getId());
	            dto.setFloore_no(floor.getFloore_no());
	            dto.setNo_Rooms(floor.getNo_Rooms());
	            dtos.add(dto);
	        }

	        return dtos;
	    }

	 @Override
	    public FloorDto updateFloor(int id, FloorDto dto) {

	        Floor floor = floorRepository.findById(id)
	                .orElseThrow(()->new RuntimeException("Floor not found"));

	        floor.setFloore_no(dto.getFloore_no());
	        floor.setNo_Rooms(dto.getNo_Rooms());

	        Floor updated = floorRepository.save(floor);

	        FloorDto response = new FloorDto();
	        response.setId(updated.getId());
	        response.setFloore_no(updated.getFloore_no());
	        response.setNo_Rooms(updated.getNo_Rooms());

	        return response;
	    }
	  @Override
	    public String  deleteFloor(int id) {

	        Floor floor = floorRepository.findById(id)
	                .orElseThrow(()->new RuntimeException("Floor not found"));

	        floorRepository.delete(floor);
	        
	        return "foore deleted ";
	    }

}
