package com.travel.main.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.main.exception.BusException;
import com.travel.main.exception.ReservationException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Reservation;
import com.travel.main.service.ReservationService;

@RestController
@CrossOrigin("*")
@RequestMapping("/reservation")
public class ReservationController {

	@Autowired
	private ReservationService reservationService;
	
	@GetMapping("/currUser/reservation/id")
	public ResponseEntity<Integer> currentUserReservationId() throws UserException{
		return new ResponseEntity<Integer>(reservationService.getCurrentUserReservationBusId(), HttpStatus.FOUND);
	}
	
	@PostMapping("/add/{busId}")
	public ResponseEntity<Reservation> addNewReservationHandler(@PathVariable Integer busId,
			@RequestBody Reservation reservation,
			@RequestParam String key) throws ReservationException, BusException, UserException {
	
		Reservation saveReservation = reservationService.addReservation(busId, reservation, key);
		
		return new ResponseEntity<Reservation>(saveReservation, HttpStatus.CREATED);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Reservation> deleteReservation(@PathVariable("id") Integer reservationId, @RequestParam String key) throws ReservationException, UserException{
		return new ResponseEntity<Reservation>(reservationService.deleteReservation(reservationId, key), HttpStatus.OK);
	}
	
	@GetMapping("/view/{rid}")
	public ResponseEntity<Reservation> viewReservationById(@PathVariable("rid") Integer reservationId, @RequestParam String key) throws ReservationException, UserException{
		return new ResponseEntity<Reservation>(reservationService.viewReservationById(reservationId, key), HttpStatus.OK);
	}
	
	@GetMapping("/viewAll")
	public ResponseEntity<List<Reservation>> viewAllReservationsHandler(@RequestParam String key) throws ReservationException, UserException{
		List<Reservation> reservation = reservationService.viewAllReservations(key);
		return new ResponseEntity<List<Reservation>>(reservation, HttpStatus.OK);
	}
	
	@PostMapping("/viewByDate")
	public ResponseEntity<List<Reservation>> viewAllReservationsByDate(@RequestParam("localDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, @RequestParam String key) throws ReservationException, UserException {
		List<Reservation> reservation = reservationService.getAllReservationsByDate(date, key);
		return new ResponseEntity<List<Reservation>>(reservation, HttpStatus.OK);
	}
	
	
	
	
	
	
	
	
	
	
}
