package com.biswal.ParkingLotSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.biswal.ParkingLotSystem.entity.ParkingLot;
import com.biswal.ParkingLotSystem.entity.Parkings;
import com.biswal.ParkingLotSystem.service.ParkingLotServiceImpl;
import com.biswal.ParkingLotSystem.service.ParkingsServiceImpl;

@RestController
public class ParkingLotController {
	
	@Autowired
	private ParkingLotServiceImpl service;
	@Autowired
	private ParkingsServiceImpl service1;
	
	@PostMapping("/saveparkings")
	public Parkings saveParkingLot(@RequestBody Parkings parking) {
		return service1.saveParking(parking);
	}
	
	@GetMapping("/findparkingbystatus")
	public List<ParkingLot> findByStatus(@RequestParam String status){
		return service.findByStatus(status);
	}
	 
	@GetMapping("/findparkingbystatus/{status}")
	public List<ParkingLot> findByStatus1(@PathVariable String status){
		return service.findByStatus(status);
	}
	
	@PostMapping("/saveparkinglots")
	public String saveParkingLot(@RequestBody ParkingLot plot) {
		return service.saveParkingLot(plot);
	}
	
	
	
}
