package com.biswal.ParkingLotSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biswal.ParkingLotSystem.entity.ParkingLot;
import com.biswal.ParkingLotSystem.entity.Parkings;
import com.biswal.ParkingLotSystem.repository.ParkingsRepo;

@Service
public class ParkingsServiceImpl implements ParkingService{
	@Autowired	
	private ParkingsRepo parkrepo;
	

	@Override
	public Parkings saveParking(Parkings parking) {
		parkrepo.save(parking);
		return parking;
	}


	@Override
	public Parkings findParkingByParkingLot(ParkingLot parkinglot) {
		
		return parkrepo.findById(parkinglot.getId()).get();//Has to be changed to if and else parking is open or not
	}
	
	
	
}
