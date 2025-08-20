package com.biswal.ParkingLotSystem.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Vehicle {
	@Id
	private String vehicleno;
	private String brand;
	private String model;
	private String color;
	@OneToMany(cascade=CascadeType.ALL)
	private Parkings parkings;
	
	public String getVehicleno() {
		return vehicleno;
	}
	public void setVehicleno(String vehicleno) {
		this.vehicleno = vehicleno;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
	@Override
	public String toString() {
		return "Vehicle [vehicleno=" + vehicleno + ", brand=" + brand + ", model=" + model + ", color=" + color + "]";
	}
	
	
}
