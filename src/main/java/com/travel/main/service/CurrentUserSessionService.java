package com.travel.main.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.LoginException;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.LoginDTO;
import com.travel.main.model.User;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.UserRepository;

import jakarta.validation.Valid;
import net.bytebuddy.utility.RandomString;

@Service
public class CurrentUserSessionService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CurrentUserSessionRepository currUserSessionRepository;
	
	
	public @Nullable CurrentUserSession userLogin(@Valid LoginDTO loginDTO) throws LoginException {
		
		User user = userRepository.findByEmail(loginDTO.getEmail());
		
		if(user == null) throw new LoginException("Please enter a valid Email & Password");
		
		
		Optional<CurrentUserSession> userDetails = currUserSessionRepository.findById(user.getUserId());
		
		if(userDetails.isPresent())
			throw new LoginException("User already present with this email.");
			
		if(user.getPassword().equals(loginDTO.getPassword())){
			String key = RandomString.make(6);
			String name = user.getFirstName().concat(" "+ user.getLastNmae());
			CurrentUserSession cUSession = new CurrentUserSession(user.getUserId(),name,key,LocalDateTime.now());
			
			currUserSessionRepository.save(cUSession);
			return cUSession;

		
		}else throw new LoginException("Please enter a valid password");
		
	}


	public @Nullable String userLogout(String key) throws LoginException {
		CurrentUserSession userSessionkey = currUserSessionRepository.findByUuid(key);
		
		if(userSessionkey == null) throw new LoginException("User not logged in with this email.");
		
		currUserSessionRepository.delete(userSessionkey);
		
		return "Logged out successfully!";
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
