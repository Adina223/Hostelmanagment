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

import com.example.demo.dto.FloorDto;
import com.example.demo.service.FloorService;

@RequestMapping("/api/floor")
@RestController
public class FloorController {

	@Autowired
	FloorService floorService;

	@PostMapping("/add")
	public String createFloor(@RequestBody FloorDto dto, @PathVariable int builduingId) {

		floorService.createFloor(dto, builduingId);
		return "floor  is added";
	}

	@GetMapping("/{id}")

	public FloorDto getFloorById(@PathVariable int id) {

		return floorService.getFloorById(id);
	}

	@GetMapping("/all")
	public List<FloorDto> getAllFloor() {
		return floorService.getAllFloors();
	}

	@PutMapping("/update")
	public FloorDto updateFloor(@RequestBody FloorDto dto, @PathVariable int id) {

		return floorService.updateFloor(id, dto);

	}

	@DeleteMapping("/delete")
	public String deleteFloor(@PathVariable int id) {
		floorService.deleteFloor(id);
		return "floor is deleted";
	}

}
