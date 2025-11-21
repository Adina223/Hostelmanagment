package com.example.demo.entity;


import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(exclude = "image") // ❗ Important: exclude byte[] from toString()

@Entity
public class Hostel {
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String address;
	private String name;
	
	private int capacity;
	private String mobileNo;
	
	private byte[] image;
	
	private String type;
	private String website;
	
		
	@OneToMany(mappedBy = "hostel" ,cascade = CascadeType.ALL,fetch = FetchType.LAZY )
	private List<Building> building;
	

	
	
//	public Hostel(int id, String address, String name, int capacity, String mobileNo, byte[] image, String type,
//			String website) {
//		super();
//		this.id = id;
//		this.address = address;
//		this.name = name;
//		this.capacity = capacity;
//		this.mobileNo = mobileNo;
//		this.image = image;
//		this.type = type;
//		this.website = website;
//	}
//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
//	public String getAddress() {
//		return address;
//	}
//	public void setAddress(String address) {
//		this.address = address;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public int getCapacity() {
//		return capacity;
//	}
//	public void setCapacity(int capacity) {
//		this.capacity = capacity;
//	}
//	public String getMobileNo() {
//		return mobileNo;
//	}
//	public void setMobileNo(String mobileNo) {
//		this.mobileNo = mobileNo;
//	}
//	public byte[] getImage() {
//		return image;
//	}
//	public void setImage(byte[] image) {
//		this.image = image;
//	}
//	public String getType() {
//		return type;
//	}
//	public void setType(String type) {
//		this.type = type;
//	}
//	public String getWebsite() {
//		return website;
//	}
//	public void setWebsite(String website) {
//		this.website = website;
//	}
//	
//	
//	@Override
//	public String toString() {
//		return "Hostel [id=" + id + ", address=" + address + ", name=" + name + ", capacity=" + capacity + ", mobileNo="
//				+ mobileNo + ", image=" + Arrays.toString(image) + ", type=" + type + ", website=" + website + "]";
//	}
//	
//	
//	
	
}
