package com.travel.main.controller;

import java.util.List;

//import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.main.exception.BusException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Bus;
import com.travel.main.service.BusService;

import lombok.extern.slf4j.Slf4j;

@RestController
@CrossOrigin("*")
@RequestMapping("/bus")
@Slf4j
@Validated
public class BusController {

	@Autowired
	private BusService busService;

	// Create a new bus
	@PostMapping
	public ResponseEntity<Bus> addBusHandler(@RequestBody Bus bus,
											 @RequestHeader(value = "Authorization", required = true) String key)
			throws BusException, UserException {
		log.info("Request to add bus: {}", bus);
		Bus addBus = busService.addBus(bus, key);

		return new ResponseEntity<>(addBus, HttpStatus.CREATED);
	}

	// Update an existing bus
	@PutMapping
	public ResponseEntity<Bus> updateBusHandler(@RequestBody Bus bus,
												@RequestHeader(value = "Authorization", required = false) String key)
			throws BusException, UserException {
		log.info("Request to update bus: {}", bus);
		Bus updateBus = busService.updateBus(bus, key);

		return new ResponseEntity<>(updateBus, HttpStatus.OK);
	}

	// Delete a bus by id
	@DeleteMapping("/{busId}")
	public ResponseEntity<Bus> deleteBus(@PathVariable("busId") Integer busId,
										 @RequestHeader(value = "Authorization", required = false) String key)
			throws BusException, UserException {
		log.info("Request to delete bus with id: {}", busId);
		Bus deleted = busService.deleteBus(busId, key);

		return new ResponseEntity<>(deleted, HttpStatus.OK);
	}

	// Get a bus by id
	@GetMapping("/{busId}")
	public ResponseEntity<Bus> viewBus(@PathVariable("busId") Integer busId,
									   @RequestHeader(value = "Authorization", required = false) String key)
			throws BusException, UserException {
		log.info("Request to view bus with id: {}", busId);
		Bus viewBusById = busService.viewBus(busId, key);

		return new ResponseEntity<>(viewBusById, HttpStatus.OK);
	}

	// Get buses by type
	@GetMapping("/type/{busType}")
	public ResponseEntity<List<Bus>> viewBusByType(@PathVariable("busType") String busType,
												   @RequestHeader(value = "Authorization", required = false) String key)
			throws BusException, UserException {
		log.info("Request to view buses by type: {}", busType);
		List<Bus> buses = busService.viewBusByType(busType, key);

		return new ResponseEntity<>(buses, HttpStatus.OK);
	}

	// Get all buses
	@GetMapping
	public ResponseEntity<List<Bus>> viewAllBuses(@RequestHeader(value = "Authorization", required = false) String key)
			throws BusException, UserException {
		log.info("Request to view all buses");

		List<Bus> viewAll = busService.viewAllBuses(key);
		return new ResponseEntity<>(viewAll, HttpStatus.OK);
	}

}