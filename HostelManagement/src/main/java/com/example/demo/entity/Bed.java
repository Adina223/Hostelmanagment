package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Bed {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String status;
	
	private int bed_no;
	
	private int price;

	

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "room_id")
	private Room room;
	
	
//
//	public Bed(int id, String status, int bed_no, int price) {
//		super();
//		this.id = id;
//		this.status = status;
//		this.bed_no = bed_no;
//		this.price = price;
//	}
//
//
//
//	public int getId() {
//		return id;
//	}
//
//
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//
//
//	public String getStatus() {
//		return status;
//	}
//
//
//
//	public void setStatus(String status) {
//		this.status = status;
//	}
//
//
//
//	public int getBed_no() {
//		return bed_no;
//	}
//
//
//
//	public void setBed_no(int bed_no) {
//		this.bed_no = bed_no;
//	}
//
//
//
//	public int getPrice() {
//		return price;
//	}
//
//
//
//	public void setPrice(int price) {
//		this.price = price;
//	}
//
//
//
//	@Override
//	public String toString() {
//		return "Bed [id=" + id + ", status=" + status + ", bed_no=" + bed_no + ", price=" + price + "]";
//	}
//	
//	
	


}
