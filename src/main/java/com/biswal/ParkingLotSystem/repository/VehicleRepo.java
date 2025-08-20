package com.biswal.ParkingLotSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.biswal.ParkingLotSystem.entity.Vehicle;

public interface VehicleRepo extends JpaRepository<Vehicle, String>{

}
