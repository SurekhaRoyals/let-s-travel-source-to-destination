package com.travel.main.exception;

import java.time.LocalDateTime;

public class Errors {
	
	private LocalDateTime timeStam;
	
	private String message;
	
	private String details;
	
	
	public Errors(LocalDateTime timeStam, String message, String details) {
		super();
		this.timeStam = timeStam;
		this.message = message;
		this.details = details;
	}

	public Errors() {
		
	}

	public LocalDateTime getTimeStam() {
		return timeStam;
	}

	public void setTimeStam(LocalDateTime timeStam) {
		this.timeStam = timeStam;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}


	@Override
	public String toString() {
		return "Errors [timeStam=" + timeStam + ", message=" + message + ", details=" + details + "]";
	}
	

	

}
