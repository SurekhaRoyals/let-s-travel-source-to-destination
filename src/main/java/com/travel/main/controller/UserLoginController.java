package com.travel.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.main.exception.LoginException;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.LoginDTO;
import com.travel.main.service.CurrentUserSessionService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/user")
public class UserLoginController {
	
	@Autowired
	private CurrentUserSessionService userLoginService;
	
	@PostMapping("/login")
	public ResponseEntity<CurrentUserSession> userLoginHandler(@Valid @RequestBody LoginDTO loginDTO) throws LoginException{
		
		return new ResponseEntity<CurrentUserSession>(userLoginService.userLogin(loginDTO), HttpStatus.ACCEPTED);
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> userLogout(@RequestParam String key) throws LoginException{
		
		return new ResponseEntity<String>(userLoginService.userLogout(key), HttpStatus.ACCEPTED);
	}
	
	
	
	
	

}
