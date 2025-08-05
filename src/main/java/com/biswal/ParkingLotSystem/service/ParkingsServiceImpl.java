package com.biswal.ParkingLotSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biswal.ParkingLotSystem.dto.ParkingLot;
import com.biswal.ParkingLotSystem.dto.Parkings;
import com.biswal.ParkingLotSystem.repository.ParkingLotRepo;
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
	
	
	
}
