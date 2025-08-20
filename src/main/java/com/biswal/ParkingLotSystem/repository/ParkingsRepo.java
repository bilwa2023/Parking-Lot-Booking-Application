package com.biswal.ParkingLotSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.biswal.ParkingLotSystem.entity.ParkingLot;
import com.biswal.ParkingLotSystem.entity.Parkings;

public interface ParkingsRepo  extends JpaRepository<Parkings, Integer>{
//	@Query("SELECT p FROM Parkings p WHERE p.parkinglot_lot_id=?1")
//	public List<Parkings> findParkingByParkingLot(ParkingLot parkinglot);
}
