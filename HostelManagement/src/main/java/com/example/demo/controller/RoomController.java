package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class RoomController {

	@Autowired
	private RoomService roomService;

	// CREATE ROOM under a Floor
	@PostMapping("/create/{floorId}")
	public ResponseEntity<RoomDto> createRoom(@RequestBody RoomDto dto, @PathVariable int floorId) {

		RoomDto response = roomService.createRoom(dto, floorId);
		return new ResponseEntity<RoomDto>(response, HttpStatus.CREATED);
	}

	// GET SINGLE ROOM
	@GetMapping("/{id}")
	public ResponseEntity<RoomDto> getRoom(@PathVariable int id) {
		return ResponseEntity.ok(roomService.getRoomById(id));
	}

	// GET ALL ROOMS
	@GetMapping("/all")
	public ResponseEntity<List<RoomDto>> getAll() {
		return ResponseEntity.ok(roomService.getAllRooms());
	}

	// UPDATE ROOM
	@PutMapping("/update/{id}")
	public ResponseEntity<RoomDto> updateRoom(@PathVariable int id, @RequestBody RoomDto dto) {

		return ResponseEntity.ok(roomService.updateRoom(id, dto));
	}

	// DELETE ROOM
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteRoom(@PathVariable int id) {

		roomService.deleteRoom(id);
		return ResponseEntity.ok("Room deleted successfully");
	}

}
