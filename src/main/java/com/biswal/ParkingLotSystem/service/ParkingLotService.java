package com.biswal.ParkingLotSystem.service;

import java.util.List;

import com.biswal.ParkingLotSystem.entity.ParkingLot;

public interface ParkingLotService{
	
	public List<ParkingLot> findByStatus(String status);
	
	public String saveParkingLot(ParkingLot plot);
}
