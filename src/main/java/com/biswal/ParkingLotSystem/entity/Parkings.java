package com.biswal.ParkingLotSystem.entity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity
public class Parkings {
	@Id
	@GeneratedValue(strategy =GenerationType.SEQUENCE )
	@Column(name="parking_id")
	private int parkingid;
	@OneToOne(cascade=CascadeType.ALL)
	private Vehicle vehicleno;
	@OneToOne(cascade=CascadeType.ALL)
	private ParkingLot parkinglot;
	private String entrytime;
	private String exittime;
	
	public int getParkingid() {
		return parkingid;
	}
	public void setParkingid(int parkingid) {
		this.parkingid = parkingid;
	}
	
	public Vehicle getVehicleno() {
		return vehicleno;
	}
	public void setVehicleno(Vehicle vehicleno) {
		this.vehicleno = vehicleno;
	}
	public ParkingLot getParkinglot() {
		return parkinglot;
	}
	public void setParkinglot(ParkingLot parkinglot) {
		this.parkinglot = parkinglot;
	}
	
	public String getEntrytime() {
		return entrytime;
	}
	public void setEntrytime(String entrytime) {
		this.entrytime = entrytime;
	}
	public String getExittime() {
		return exittime;
	}
	public void setExittime(String exittime) {
		this.exittime = exittime;
	}
	@Override
	public String toString() {
		return "Parkings [parkingid=" + parkingid + ", vehicleno=" + vehicleno + ", parkinglot=" + parkinglot
				+ ", entrytime=" + entrytime + ", exittime=" + exittime + "]";
	}
	
	
	
}
