package com.travel.main.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Pattern.Flag;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class User {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	
	@Email(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", flags = Flag.CASE_INSENSITIVE, message = "Email format must be valid" )
	private String email;
	
	@Size(min = 6, message = "Password length must be between 6 to 10 characters")
	@Size(max = 10, message = "Password length must be between 6 to 10")
	private String password;
	
	private String firstName;
	
	private String lastNmae;
	
	@NotBlank
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number must be 10 digits")
	private String contact;
	
	@JsonIgnore
	@OneToOne
	private Reservation reservation;
	
	
}
