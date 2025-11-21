package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BuildingDto {

	private int id;
	private int floor;
	private String name;
	private String warden;

	// private int hostel_id;

	private List<FloorDto> floorId;
}
