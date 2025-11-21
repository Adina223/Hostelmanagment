package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.BedService;
@RequestMapping("/api")
@RestController
public class BedController {

	@Autowired
	BedService bedService;

	@Autowired
	private BedService bedService;

// CREATE BED under a Room
	@PostMapping("/create/{roomId}")
	public ResponseEntity<BedDto> createBed(@RequestBody BedDto dto, @PathVariable int roomId) {

		BedDto response = bedService.createBed(dto, roomId);
		return new ResponseEntity<BedDto>(response, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<BedDto> getBed(@PathVariable int id) {
		return ResponseEntity.ok(bedService.getBedById(id));
	}

	@GetMapping("/all")
	public ResponseEntity<List<BedDto>> getAll() {
		return ResponseEntity.ok(bedService.getAllBeds());
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<BedDto> updateBed(@PathVariable int id, @RequestBody BedDto dto) {

		return ResponseEntity.ok(bedService.updateBed(id, dto));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteBed(@PathVariable int id) {

		bedService.deleteBed(id);
		return ResponseEntity.ok("Bed deleted successfully");
	}
}
