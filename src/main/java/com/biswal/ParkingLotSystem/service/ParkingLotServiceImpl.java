package com.biswal.ParkingLotSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biswal.ParkingLotSystem.entity.ParkingLot;
import com.biswal.ParkingLotSystem.repository.ParkingLotRepo;

@Service
public class ParkingLotServiceImpl implements ParkingLotService{
	@Autowired	
	private ParkingLotRepo plotrepo;
	
	
	
	@Override
	public List<ParkingLot> findByStatus(String status) {
		List<ParkingLot> plot1=plotrepo.findByStatus();
		return plot1;
		
	}

	@Override
	public String saveParkingLot(ParkingLot plot) {
		plotrepo.save(plot);
		return "ParkingLot got  saved";
	}
	
	
	
}
