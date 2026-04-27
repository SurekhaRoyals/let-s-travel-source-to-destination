package com.travel.main.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.UserException;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.User;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CurrentUserSessionRepository sRepo;

	
	
	public User addUser(User user) throws UserException {
		User u = userRepository.findByEmail(user.getEmail());
		if(u != null) {
			throw new UserException("User already exist with this Email Id : "+user.getEmail());
		}
		
		return userRepository.save(user);
	}



	public @Nullable User updateUser(User user, String key) throws UserException {
			CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to update user");
		
		User curr = userRepository.findById(user.getUserId()).orElseThrow(
				() -> new UserException("User with UserId "+user.getUserId()+" does not exist"));
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			if(user.getContact() != null) curr.setContact(user.getContact());
			if(user.getEmail() != null) curr.setEmail(user.getEmail());
			if(user.getFirstName() != null) curr.setFirstName(user.getFirstName());
			if(user.getLastNmae() != null) curr.setLastNmae(user.getLastNmae());
			if(user.getPassword() != null) curr.setPassword(user.getPassword());
			 User saveUserData = userRepository.save(curr);
			 return saveUserData;
		}
		if(user.getUserId() == loggedUser.getUserId()) {
			if(user.getContact() != null) curr.setContact(user.getContact());
			if(user.getEmail() != null) curr.setEmail(user.getEmail());
			if(user.getFirstName() != null) curr.setFirstName(user.getFirstName());
			if(user.getLastNmae() != null) curr.setLastNmae(user.getLastNmae());
			if(user.getPassword() != null) curr.setPassword(user.getPassword());
			
			User save = userRepository.save(curr);
			return save;
		}
		else throw new UserException("Access denied");
		
			}



	public @Nullable User deleteUser(Integer userId, String key) throws UserException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to update user");
		
		User u = userRepository.findById(userId).orElseThrow(
				() -> new UserException("User with UserId "+userId+" does not exist"));
			
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			userRepository.delete(u);
			return u;
		}
		if(u.getUserId() == loggedUser.getUserId()) {
			userRepository.delete(u);
			sRepo.delete(loggedUser);
			return u;
		}
		else throw new UserException("Access denied.");
	}



	public User viewUser(Integer userId, String key) throws UserException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to update user");
			
		if (loggedUser.getType().equalsIgnoreCase("Admin")) {

			User u = userRepository.findById(userId)
					.orElseThrow(() -> new UserException("User with User Id " + userId + " does not exist"));

			return u;
		} else if (loggedUser.getType().equalsIgnoreCase("user")) {
			User u = userRepository.findById(userId)
					.orElseThrow(() -> new UserException("User with User Id " + userId + " does not exist"));
			if (u.getUserId() == loggedUser.getUserId()) {
				return u;
			} else {
				throw new UserException("Invalid User details, please login first");
			}
		} else
			throw new UserException("Access denied");
	}



	public List<User> viewAllUsers(String key) throws UserException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to update user");
				
		if (loggedUser.getType().equalsIgnoreCase("Admin")) {

			List<User> users = userRepository.findAll();
			if (users.size() != 0) {
				return users;
			} else {
				throw new UserException("No User Found.");
			}
		} else
			throw new UserException("Access denied");
	}
		
		
		

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
