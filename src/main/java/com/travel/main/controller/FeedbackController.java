package com.travel.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.main.exception.BusException;
import com.travel.main.exception.FeedBackException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Feedback;
import com.travel.main.service.FeedbackService;
import com.travel.main.service.ReservationService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/feedback")
public class FeedbackController {
	
	@Autowired
	private FeedbackService fService;
	
	@Autowired
	private ReservationService rService;
	
	
	
	@PostMapping("/add")
	public ResponseEntity<String> addFeedbackHandler(@Valid @RequestBody Feedback feedback, @RequestParam String key) throws /*FeedbackException,*/ UserException, BusException, FeedBackException{
	Integer busId = rService.getCurrentUserReservationBusId();
		return new ResponseEntity<String>(fService.addFeedback(busId, feedback, key), HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Feedback> updateFeedbackHandler(@Valid @RequestBody Feedback feedback, @RequestParam String key) throws FeedBackException, UserException {
		
		Feedback fb = fService.updateFeedback(feedback, key);
		return new ResponseEntity<Feedback>(fb, HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/view/{feedbackId}")
	public ResponseEntity<Feedback> viewFeedbackHandler(@PathVariable("feedbackId") Integer feedbackId, @RequestParam String key) throws FeedBackException, UserException{
		Feedback f = fService.viewFeedbackUsingId(feedbackId, key);
		
		return new ResponseEntity<Feedback>(f, HttpStatus.FOUND);
		
	}
	@GetMapping("/viewAll")
	public ResponseEntity<List<Feedback>> viewAllFeedback(@RequestParam String key) throws FeedBackException, UserException{
		List<Feedback> f = fService.viewAllFeedback(key);
		return new ResponseEntity<List<Feedback>>(f,HttpStatus.FOUND);
	}

	

}
