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
public class Floor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int  floore_no;
	private int no_Rooms;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id",referencedColumnName = "id")
	private Building building;
	
	
	@OneToMany(mappedBy = "floors",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<Room> room;
	
//	private int building_id;
	
	
//	public Floors(int id, int floore_no, int no_Rooms) {
//		super();
//		this.id = id;
//		this.floore_no = floore_no;
//		this.no_Rooms = no_Rooms;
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
//	public int getFloore_no() {
//		return floore_no;
//	}
//
//
//	public void setFloore_no(int floore_no) {
//		this.floore_no = floore_no;
//	}
//
//
//	public int getNo_Rooms() {
//		return no_Rooms;
//	}
//
//
//	public void setNo_Rooms(int no_Rooms) {
//		this.no_Rooms = no_Rooms;
//	}
//
//
//	@Override
//	public String toString() {
//		return "Floors [id=" + id + ", floore_no=" + floore_no + ", no_Rooms=" + no_Rooms + "]";
//	}
//	
//	
	
	
}
