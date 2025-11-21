package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HostelDto {

	private int id;
	private String address;
	private String name;
	private int capacity;
	private String mobileNo;
	
	private String type;
	private String website;

	private List<BuildingDto> building;
}
