package com.javaweb.model;

import java.util.List;

public class BuildingDTO {
	private String name;
	private Integer numberOfBasement;
	private String address;
	private String rentArea ;
	private Long floorarea ;
	public String getRentArea() {
		return rentArea;
	}

	public void setRentArea(String rentArea) {
		this.rentArea = rentArea;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	// private String ward;
	// private String street ;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getNumberOfBasement() {
		return numberOfBasement;
	}

	public void setNumberOfBasement(Integer numberOfBasement) {
		this.numberOfBasement = numberOfBasement;
	}
	// public String getWard() {
	// return ward;
	// }
	// public void setWard(String ward) {
	// this.ward = ward;
	// }
	// public String getStreet() {
	// return street;
	// }
	// public void setStreet(String street) {
	// this.street = street;
	// }

	public Long getFloorarea() {
		return floorarea;
	}

	public void setFloorarea(Long floorarea) {
		this.floorarea = floorarea;
	}

	

}
