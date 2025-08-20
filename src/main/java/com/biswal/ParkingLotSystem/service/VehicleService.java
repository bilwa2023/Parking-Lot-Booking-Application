package com.biswal.ParkingLotSystem.service;

import com.biswal.ParkingLotSystem.entity.Vehicle;

public interface VehicleService {
	public Vehicle findVehicle(String id);
	
	public Vehicle saveVehicle(Vehicle vehicle);
}
