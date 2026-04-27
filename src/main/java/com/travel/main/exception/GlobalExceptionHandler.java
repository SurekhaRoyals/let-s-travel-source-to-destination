package com.travel.main.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserException.class)
	public ResponseEntity<Errors> userExceptionHandler(UserException uException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(uException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(BusException.class)
	public ResponseEntity<Errors> busExceptionHandler(BusException bException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(bException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ReservationException.class)
	public ResponseEntity<Errors> reservationExceptionHandler(ReservationException rException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(rException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(LoginException.class)
	public ResponseEntity<Errors> loginExceptionHandler(LoginException lException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(lException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(RouteException.class)
	public ResponseEntity<Errors> routeExceptionHandler(RouteException routeException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(routeException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(FeedBackException.class)
	public ResponseEntity<Errors> feedbackExceptionHandler(FeedBackException feedbackException, WebRequest request){
		
		Errors err = new Errors();
		err.setTimeStam(LocalDateTime.now());
		err.setMessage(feedbackException.getMessage());
		err.setDetails(request.getDescription(false));
		return new ResponseEntity<Errors>(err, HttpStatus.BAD_REQUEST);
	}

}
