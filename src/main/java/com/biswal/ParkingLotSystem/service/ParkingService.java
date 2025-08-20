package com.biswal.ParkingLotSystem.service;

import com.biswal.ParkingLotSystem.entity.ParkingLot;
import com.biswal.ParkingLotSystem.entity.Parkings;

public interface ParkingService {
	
	public Parkings saveParking(Parkings parking);
	
	public Parkings findParkingByParkingLot(ParkingLot parkinglot);
	
	
	
}
