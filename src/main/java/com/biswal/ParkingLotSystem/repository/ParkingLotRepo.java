package com.biswal.ParkingLotSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.biswal.ParkingLotSystem.entity.ParkingLot;

public interface ParkingLotRepo extends JpaRepository<ParkingLot, Integer>{
	
	@Query("SELECT p FROM ParkingLot p WHERE p.status=status")
	List<ParkingLot> findByStatus();
	
}
