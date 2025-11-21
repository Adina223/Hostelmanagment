package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.RoomDto;

public interface RoomService {

	public RoomDto createRoom(RoomDto roomDto, int floorId);

	public RoomDto getRoomById(int id);

	public List<RoomDto> getAllRooms();

	public RoomDto updateRoom(int id, RoomDto roomDto);

	public String deleteRoom(int id);

}
