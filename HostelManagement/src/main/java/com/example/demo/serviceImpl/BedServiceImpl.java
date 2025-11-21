package com.example.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BedDto;
import com.example.demo.entity.Bed;
import com.example.demo.entity.Room;
import com.example.demo.repository.BedRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.service.BedService;

@Service
public class BedServiceImpl implements BedService {

	@Autowired
    private BedRepository bedRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public BedDto createBed(BedDto dto, int roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Bed bed = new Bed();
        bed.setBed_no(dto.getBed_no());
        bed.setStatus(dto.getStatus());
        bed.setPrice(dto.getPrice());
        bed.setRoom(room);

        Bed saved = bedRepository.save(bed);

        BedDto response = new BedDto();
        response.setId(saved.getId());
        response.setBed_no(saved.getBed_no());
        response.setStatus(saved.getStatus());
        response.setPrice(saved.getPrice());

        return response;
    }

    @Override
    public BedDto getBedById(int id) {

        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        BedDto dto = new BedDto();
        dto.setId(bed.getId());
        dto.setBed_no(bed.getBed_no());
        dto.setStatus(bed.getStatus());
        dto.setPrice(bed.getPrice());

        return dto;
    }

    @Override
    public List<BedDto> getAllBeds() {

        List<Bed> beds = bedRepository.findAll();
        List<BedDto> dtos = new ArrayList<>();

        for (Bed bed : beds) {
            BedDto dto = new BedDto();

            dto.setId(bed.getId());
            dto.setBed_no(bed.getBed_no());
            dto.setStatus(bed.getStatus());
            dto.setPrice(bed.getPrice());

            dtos.add(dto);
        }

        return dtos;
    }

    @Override
    public BedDto updateBed(int id, BedDto dto) {

        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        bed.setBed_no(dto.getBed_no());
        bed.setStatus(dto.getStatus());
        bed.setPrice(dto.getPrice());

        Bed updated = bedRepository.save(bed);

        BedDto response = new BedDto();
        response.setId(updated.getId());
        response.setBed_no(updated.getBed_no());
        response.setStatus(updated.getStatus());
        response.setPrice(updated.getPrice());

        return response;
    }

    @Override
    public String deleteBed(int id) {

        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        bedRepository.delete(bed);
        
       return "bed is deleted";
    }
}
