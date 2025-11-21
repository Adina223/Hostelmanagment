package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.example.demo.dto.HostelDto;
import com.example.demo.service.HostelService;

@RestController
@RequestMapping("/api")
public class HostelController {

	@Autowired
	HostelService hostelService;

	@PostMapping("/hostel")
	public void addHoastel(@RequestBody HostelDto dto)

	{
		hostelService.saveHostel(dto);
	}

	@GetMapping("/all")
	public List<HostelDto> getAllHostels() {
		return hostelService.getAllHostels();
	}

	@GetMapping("/{id}")
	public HostelDto getHostelById(@PathVariable int id) {
		return hostelService.getHostelById(id);
	}

	@GetMapping("/hostels")
	public ResponseEntity<List<HostelDto>> getAllHostelsList() {
		List<HostelDto> hostels = hostelService.getAllHostelsList();
		return ResponseEntity.ok(hostels);
	}

	@GetMapping("/hostel/list/{id}")
	public HostelDto getHostelListById(@PathVariable int id) {
		return hostelService.getHostelListById(id);
	}

	@PutExchange("/{id}")
	public ResponseEntity<HostelDto> updateHostel(@PathVariable int id, @RequestBody HostelDto hostelDto) {
		HostelDto updated = hostelService.updateHostel(id, hostelDto);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteHostel(@PathVariable int id) {
		hostelService.deleteHostel(id);
		return ResponseEntity.ok("Hostel deleted successfully");
	}

}
