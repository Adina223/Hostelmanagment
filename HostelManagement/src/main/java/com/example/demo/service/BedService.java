package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.BedDto;

public interface BedService {

	public BedDto createBed(BedDto bedDto, int roomId);

	public BedDto getBedById(int id);

	public List<BedDto> getAllBeds();

	public BedDto updateBed(int id, BedDto bedDto);

	public String deleteBed(int id);

}
