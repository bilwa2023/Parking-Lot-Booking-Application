package com.biswal.ParkingLotSystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="parking_lot")
public class ParkingLot {
	@Id
	@Column(name="lot_id")
	private int id;
	private String status;
	private int wheeler;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getWheeler() {
		return wheeler;
	}
	public void setWheeler(int wheeler) {
		this.wheeler = wheeler;
	}
	
	@Override
	public String toString() {
		return "ParkingLot [id=" + id + ", status=" + status + ", wheeler=" + wheeler + "]";
	}
	
}
