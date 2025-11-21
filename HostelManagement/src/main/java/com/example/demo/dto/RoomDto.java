package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomDto {

	private int id;
    private int roomNo;
    private int sharing;
    private String type;

    private int floor_id;        
    private List<BedDto> bedId;    
}
