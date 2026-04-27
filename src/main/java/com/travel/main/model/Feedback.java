package com.travel.main.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Feedback {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer feedbackId;
	
	@Min(value = 1, message = "Driver rating should be between 1 to 5")
	@Max(value = 5, message = "Driver rating should be between 1 to 5")
	private Double driverRating;
	
	@Min(value = 1, message = "Service rating should be between 1 to 5")
	@Max(value = 5, message = "Service rating should be between 1 to 5")
	private Double serviceRating;
	
	@Min(value = 1, message = "Overall rating should be between 1 to 5")
	@Max(value = 5, message = "Overall rating should be between 1 to 5")
	private Double overallRating;
	
	private String comments;
	
	
	@JsonFormat(pattern = "yyyy-MM-dd", shape = Shape.STRING)
	@PastOrPresent(message = "Date should be current date or past date")
	private LocalDate fbDate = LocalDate.now();
	
	@JsonIgnore
	@OneToOne
	private User user;
	
	@JsonIgnore
	@OneToOne
	private Bus bus;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
