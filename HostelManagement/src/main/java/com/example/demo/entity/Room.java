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
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int roomNo;
	private int sharing;
	private String type;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "floor_id")
	private Floor floors;
	
	@OneToMany(mappedBy = "room",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<Bed> beds;
	
//	
//	public Room(int id, int roomNo, int sharing, String type) {
//		super();
//		this.id = id;
//		this.roomNo = roomNo;
//		this.sharing = sharing;
//		this.type = type;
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
//	public int getRoomNo() {
//		return roomNo;
//	}
//
//
//	public void setRoomNo(int roomNo) {
//		this.roomNo = roomNo;
//	}
//
//
//	public int getSharing() {
//		return sharing;
//	}
//
//
//	public void setSharing(int sharing) {
//		this.sharing = sharing;
//	}
//
//
//	public String getType() {
//		return type;
//	}
//
//
//	public void setType(String type) {
//		this.type = type;
//	}
//
//
//	@Override
//	public String toString() {
//		return "Room [id=" + id + ", roomNo=" + roomNo + ", sharing=" + sharing + ", type=" + type + "]";
//	}
//	
//	
	
	
}
