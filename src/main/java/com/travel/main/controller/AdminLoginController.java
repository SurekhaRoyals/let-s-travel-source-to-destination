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
import com.travel.main.model.AdminDto;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.service.AdminService;

@RestController
@CrossOrigin("*")
@RequestMapping("/admin")
public class AdminLoginController {

	@Autowired
	private AdminService adminService;


	@PostMapping("/login")
	public ResponseEntity<CurrentUserSession> adminLoginHandler(@RequestBody AdminDto adminDto) throws LoginException{
		return new ResponseEntity<CurrentUserSession>(adminService.logIntoAccount(adminDto),HttpStatus.ACCEPTED);
	
		
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> adminLogoutHandler(@RequestParam String key) throws LoginException{
		String message = adminService.logoutFromAccount(key);
		return new ResponseEntity<String>(message, HttpStatus.ACCEPTED);
	}





}
