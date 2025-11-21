package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.HostelDto;

public interface HostelService {

	public String saveHostel(HostelDto hostelDto);

	public List<HostelDto> getAllHostels();

	public HostelDto getHostelById(int id);

	public List<HostelDto> getAllHostelsList();

	public HostelDto getHostelListById(int id);

	public HostelDto updateHostel(int id, HostelDto hostelDto);
	
    public String deleteHostel(int id);

}
