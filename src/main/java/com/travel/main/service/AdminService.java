package com.travel.main.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.LoginException;
import com.travel.main.model.Admin;
import com.travel.main.model.AdminDto;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.repository.CurrentUserSessionRepository;

import net.bytebuddy.utility.RandomString;

@Service
public class AdminService {
	
	@Autowired
	private CurrentUserSessionRepository sRepo;

	public CurrentUserSession logIntoAccount(AdminDto adminDto) throws LoginException {
		
		Admin admin = new Admin();
		
		if(!admin.username.equalsIgnoreCase(adminDto.getEmail())) {
			throw new LoginException("Please enter a valid username");
		}
		Optional<CurrentUserSession> validUserSession = sRepo.findById(admin.id);
		
		if(validUserSession.isPresent()) {
			throw new LoginException("Admin already logged in with this username");
		}
		
		if(admin.password.equals(adminDto.getPassword())) {
			String key = RandomString.make(6);
			CurrentUserSession currentUserSession = new CurrentUserSession(admin.id,"admin", key, LocalDateTime.now());
			sRepo.save(currentUserSession);
			return currentUserSession;
		
		}else {
			throw new LoginException("Please enter a valid password");
		}
	}

	public String logoutFromAccount(String key) throws LoginException {
		
		CurrentUserSession validUserSession = sRepo.findByUuid(key);
		if(validUserSession == null) {
			throw new LoginException("Admin not Logged-In with this username");
		}
		sRepo.delete(validUserSession);
		return "Logged out successfully";
	}

}
