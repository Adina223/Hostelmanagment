package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class FloorDto {
	
	private int id;
	private int floore_no;
	private int no_Rooms;

	private int building_id;
	private List<RoomDto> room_id;

}
