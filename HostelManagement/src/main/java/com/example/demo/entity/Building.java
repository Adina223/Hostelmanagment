package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
@Data

@Entity
public class Building {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id ;
	private int floor;  
	private String name;
	private String warden;
	
	 @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "hostel_id")
	private Hostel hostel;
	 
		
	 @OneToMany(mappedBy = "building" ,cascade = CascadeType.ALL,fetch = FetchType.LAZY )
	 private List<Floor> floors;

//	
//	
//	
//	public Building(int id, int floors, String name, String warden) {
//		super();
//		this.id = id;
//		this.floors = floors;
//		this.name = name;
//		this.warden = warden;
//		
//
//	}
//
//
//	public int getId() {
//		return id;
//	}
//
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//
//	public int getFloors() {
//		return floors;
//	}
//
//
//	public void setFloors(int floors) {
//		this.floors = floors;
//	}
//
//
//	public String getName() {
//		return name;
//	}
//
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//
//	public String getWarden() {
//		return warden;
//	}
//
//
//	public void setWarden(String warden) {
//		this.warden = warden;
//	}
//
//
//	@Override
//	public String toString() {
//		return "Building [id=" + id + ", floors=" + floors + ", name=" + name + ", warden=" + warden + "]";
//	}
//	
//	

	
}
