package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BedDto;
import com.example.demo.dto.BuildingDto;
import com.example.demo.dto.FloorDto;
import com.example.demo.dto.HostelDto;
import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Building;
import com.example.demo.entity.Floor;
import com.example.demo.entity.Hostel;
import com.example.demo.entity.Room;
import com.example.demo.repository.HostelRepository;
import com.example.demo.service.HostelService;

@Service
public class HostlServiceImpl implements HostelService {

	@Autowired
	HostelRepository hostelRepository;

	@Override
	public String saveHostel(HostelDto hostelDto) {

		Hostel hostel = new Hostel();

		hostel.setAddress(hostelDto.getAddress());
		hostel.setName(hostelDto.getName());
		hostel.setCapacity(hostelDto.getCapacity());
		hostel.setMobileNo(hostelDto.getMobileNo());
		hostel.setType(hostelDto.getType());
		hostel.setWebsite(hostelDto.getWebsite());

		List<Building> buildings = new ArrayList<>();

		for (BuildingDto buildingdto : hostelDto.getBuilding()) {
			Building building = new Building();

			building.setFloor(buildingdto.getFloor());
			building.setName(buildingdto.getName());
			building.setWarden(buildingdto.getWarden());

			building.setHostel(hostel);

			List<Floor> floors = new ArrayList<>();

			for (FloorDto floorDto : buildingdto.getFloorId()) {
				Floor floor = new Floor();

				floor.setFloore_no(floorDto.getFloore_no());
				floor.setNo_Rooms(floorDto.getNo_Rooms());
				floor.setBuilding(building);

				List<Room> rooms = new ArrayList<>();

				for (RoomDto roomDto : floorDto.getRoom_id()) {
					Room room = new Room();

					room.setRoomNo(roomDto.getRoomNo());
					room.setSharing(roomDto.getSharing());
					room.setType(roomDto.getType());
					room.setFloors(floor);

					List<Bed> beds = new ArrayList<>();

					for (BedDto bedDto : roomDto.getBedId()) {
						Bed bed = new Bed();
						bed.setStatus(bedDto.getStatus());
						bed.setBed_no(bedDto.getBed_no());
						bed.setPrice(bedDto.getPrice());
						bed.setRoom(room);
						beds.add(bed);

					}
					room.setBeds(beds);
					rooms.add(room);
				}

				floor.setRoom(rooms);
				floors.add(floor);
			}
			building.setFloors(floors);
			buildings.add(building);
		}

		hostel.setBuilding(buildings);

		hostelRepository.save(hostel);

		return "Hostel is save in the data base";
	}

	@Override
	public List<HostelDto> getAllHostels() {

		List<Hostel> hostels = hostelRepository.findAll();
		List<HostelDto> hostelDtos = new ArrayList<HostelDto>();

		for (Hostel hostel : hostels) {

			HostelDto hostelDto = new HostelDto();

			hostelDto.setId(hostel.getId());
			hostelDto.setName(hostel.getName());
			hostelDto.setAddress(hostel.getAddress());
			hostelDto.setCapacity(hostel.getCapacity());
			hostelDto.setMobileNo(hostel.getMobileNo());
			hostelDto.setType(hostel.getType());
			hostelDto.setWebsite(hostel.getWebsite());

			// ---- BUILDINGS ----
			List<BuildingDto> buildingDtos = new ArrayList<BuildingDto>();
			List<Building> buildings = hostel.getBuilding();

			for (Building building : buildings) {
				BuildingDto buildingDto = new BuildingDto();

				buildingDto.setId(building.getId());
				buildingDto.setName(building.getName());
				buildingDto.setWarden(building.getWarden());
				buildingDto.setFloor(building.getFloor());

				// ---- FLOORS ----
				List<FloorDto> floorDtos = new ArrayList<FloorDto>();
				List<Floor> floors = building.getFloors();

				for (Floor floor : floors) {
					FloorDto floorDto = new FloorDto();

					floorDto.setId(floor.getId());
					floorDto.setFloore_no(floor.getFloore_no());
					floorDto.setNo_Rooms(floor.getNo_Rooms());

					// ---- ROOMS ----
					List<RoomDto> roomDtos = new ArrayList<RoomDto>();
					List<Room> rooms = floor.getRoom();

					for (Room room : rooms) {
						RoomDto roomDto = new RoomDto();

						roomDto.setId(room.getId());
						roomDto.setRoomNo(room.getRoomNo());
						roomDto.setSharing(room.getSharing());
						roomDto.setType(room.getType());

						List<BedDto> bedDtos = new ArrayList<BedDto>();
						List<Bed> beds = room.getBeds();

						for (Bed bed : beds) {
							BedDto bedDto = new BedDto();

							bedDto.setId(bed.getId());
							bedDto.setBed_no(bed.getBed_no());
							bedDto.setStatus(bed.getStatus());
							bedDto.setPrice(bed.getPrice());

							bedDtos.add(bedDto);
						}

						roomDto.setBedId(bedDtos);
						roomDtos.add(roomDto);
					}

					floorDto.setRoom_id(roomDtos);
					floorDtos.add(floorDto);
				}

				buildingDto.setFloorId(floorDtos);
				buildingDtos.add(buildingDto);
			}

			hostelDto.setBuilding(buildingDtos);
			hostelDtos.add(hostelDto);
		}

		return hostelDtos;
	}

	@Override
	public HostelDto getHostelById(int id) {

		Hostel hostel = hostelRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Hostel not found with id " + id));

		HostelDto hostelDto = new HostelDto();

		hostelDto.setId(hostel.getId());
		hostelDto.setName(hostel.getName());
		hostelDto.setAddress(hostel.getAddress());
		hostelDto.setCapacity(hostel.getCapacity());
		hostelDto.setMobileNo(hostel.getMobileNo());
		hostelDto.setType(hostel.getType());
		hostelDto.setWebsite(hostel.getWebsite());

		// ---- BUILDINGS ----
		List<BuildingDto> buildingDtos = new ArrayList<BuildingDto>();
		List<Building> buildings = hostel.getBuilding();

		for (Building building : buildings) {
			BuildingDto buildingDto = new BuildingDto();

			buildingDto.setId(building.getId());
			buildingDto.setName(building.getName());
			buildingDto.setWarden(building.getWarden());
			buildingDto.setFloor(building.getFloor());

			// ---- FLOORS ----
			List<FloorDto> floorDtos = new ArrayList<FloorDto>();
			List<Floor> floors = building.getFloors();

			for (Floor floor : floors) {
				FloorDto floorDto = new FloorDto();

				floorDto.setId(floor.getId());
				floorDto.setFloore_no(floor.getFloore_no());
				floorDto.setNo_Rooms(floor.getNo_Rooms());

				// ---- ROOMS ----
				List<RoomDto> roomDtos = new ArrayList<RoomDto>();
				List<Room> rooms = floor.getRoom();

				for (Room room : rooms) {
					RoomDto roomDto = new RoomDto();

					roomDto.setId(room.getId());
					roomDto.setRoomNo(room.getRoomNo());
					roomDto.setSharing(room.getSharing());
					roomDto.setType(room.getType());

					// ---- BEDS ----
					List<BedDto> bedDtos = new ArrayList<BedDto>();
					List<Bed> beds = room.getBeds();

					for (Bed bed : beds) {
						BedDto bedDto = new BedDto();

						bedDto.setId(bed.getId());
						bedDto.setBed_no(bed.getBed_no());
						bedDto.setStatus(bed.getStatus());
						bedDto.setPrice(bed.getPrice());

						bedDtos.add(bedDto);
					}

					roomDto.setBedId(bedDtos);
					roomDtos.add(roomDto);
				}

				floorDto.setRoom_id(roomDtos);
				floorDtos.add(floorDto);
			}

			buildingDto.setFloorId(floorDtos);
			buildingDtos.add(buildingDto);
		}

		hostelDto.setBuilding(buildingDtos);
		return hostelDto;
	}

	@Override
	public List<HostelDto> getAllHostelsList() {
		List<Hostel> hostels = hostelRepository.findAll();

		List<HostelDto> result = new ArrayList<HostelDto>();

		for (Hostel hostel : hostels) {
			HostelDto dto = new HostelDto();
			dto.setName(hostel.getName());
			dto.setAddress(hostel.getAddress());
			dto.setCapacity(hostel.getCapacity());
			dto.setMobileNo(hostel.getMobileNo());
			dto.setType(hostel.getType());
			dto.setWebsite(hostel.getWebsite());

			result.add(dto);
		}

		return result;
	}

	@Override
	public HostelDto getHostelListById(int id) {

		Hostel hostel = hostelRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Hostel not found with id " + id));

		HostelDto dto = new HostelDto();
		dto.setName(hostel.getName());
		dto.setAddress(hostel.getAddress());
		dto.setCapacity(hostel.getCapacity());
		dto.setMobileNo(hostel.getMobileNo());
		dto.setType(hostel.getType());
		dto.setWebsite(hostel.getWebsite());

		return dto;
	}

	@Override
	public HostelDto updateHostel(int id, HostelDto hostelDto) {

		Hostel hostel = hostelRepository.findById(id).orElseThrow(() -> new RuntimeException("Hostel not found "));

		hostel.setName(hostelDto.getName());
		hostel.setAddress(hostelDto.getAddress());
		hostel.setCapacity(hostelDto.getCapacity());
		hostel.setMobileNo(hostelDto.getMobileNo());
		hostel.setType(hostelDto.getType());
		hostel.setWebsite(hostelDto.getWebsite());

		Hostel updated = hostelRepository.save(hostel);

		HostelDto response = new HostelDto();
		response.setId(updated.getId());
		response.setName(updated.getName());
		response.setAddress(updated.getAddress());
		response.setCapacity(updated.getCapacity());
		response.setMobileNo(updated.getMobileNo());
		response.setType(updated.getType());
		response.setWebsite(updated.getWebsite());

		return response;
	}

	@Override
	public String deleteHostel(int id) {
		Hostel hostel = hostelRepository.findById(id).orElseThrow(() -> new RuntimeException("Hostel not found  "));
		hostelRepository.delete(hostel);

		return "hostel delete ";

	}

}
