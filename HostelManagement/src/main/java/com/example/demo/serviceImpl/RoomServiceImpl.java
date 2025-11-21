package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Floor;
import com.example.demo.entity.Room;
import com.example.demo.repository.FloorRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

	@Autowired
	FloorRepository floorRepository;

	@Autowired
	RoomRepository roomRepository;

	@Override
	public RoomDto createRoom(RoomDto dto, int floorId) {

		Floor floor = floorRepository.findById(floorId).orElseThrow(() -> new RuntimeException("Floor not found"));

		Room room = new Room();
		room.setRoomNo(dto.getRoomNo());
		room.setSharing(dto.getSharing());
		room.setType(dto.getType());
		room.setFloors(floor);

		Room saved = roomRepository.save(room);

		RoomDto response = new RoomDto();
		response.setId(saved.getId());
		response.setRoomNo(saved.getRoomNo());
		response.setSharing(saved.getSharing());
		response.setType(saved.getType());

		return response;
	}

	@Override
	public RoomDto getRoomById(int id) {

		Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));

		RoomDto dto = new RoomDto();
		dto.setId(room.getId());
		dto.setRoomNo(room.getRoomNo());
		dto.setSharing(room.getSharing());
		dto.setType(room.getType());

		return dto;
	}

	@Override
	public List<RoomDto> getAllRooms() {

		List<Room> rooms = roomRepository.findAll();
		List<RoomDto> dtos = new ArrayList<>();

		for (Room room : rooms) {
			RoomDto dto = new RoomDto();
			dto.setId(room.getId());
			dto.setRoomNo(room.getRoomNo());
			dto.setSharing(room.getSharing());
			dto.setType(room.getType());
			dtos.add(dto);
		}

		return dtos;
	}

	@Override
	public RoomDto updateRoom(int id, RoomDto dto) {

		Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));

		room.setRoomNo(dto.getRoomNo());
		room.setSharing(dto.getSharing());
		room.setType(dto.getType());

		Room updated = roomRepository.save(room);

		RoomDto response = new RoomDto();
		response.setId(updated.getId());
		response.setRoomNo(updated.getRoomNo());
		response.setSharing(updated.getSharing());
		response.setType(updated.getType());

		return response;
	}

	@Override
	public String deleteRoom(int id) {

		Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));

		roomRepository.delete(room);

		return "room deleted";
	}

}
