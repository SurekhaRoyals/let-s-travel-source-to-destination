package com.travel.main.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.BusException;
import com.travel.main.exception.FeedBackException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Bus;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.Feedback;
import com.travel.main.model.User;
import com.travel.main.repository.BusRepository;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.FeedbackRepository;
import com.travel.main.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class FeedbackService {

	
	
	@Autowired
	private FeedbackRepository fbRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private BusRepository busRepo;
	
	@Autowired
	private CurrentUserSessionRepository sRepo;
	
	
	public @Nullable String addFeedback(Integer busId, @Valid Feedback feedback, String key) throws UserException, BusException, FeedBackException {

		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add feedback");
		
		User user = userRepo.findById(loggedUser.getUserId()).orElseThrow(
				() -> new UserException("User with Id "+ loggedUser.getUserId()+" not found"));
		
		if(user.getUserId() == loggedUser.getUserId()) {
			Bus b = busRepo.findById(busId).orElseThrow(
					() -> new BusException("Bus with Id "+busId+" not found"));
			
			if(feedback == null) throw new FeedBackException("Feedback is null. Please provide valid feedback data");
		
		feedback.setBus(b);
		feedback.setUser(user);
		Feedback saveFeedback = fbRepo.save(feedback);
		
		if(saveFeedback == null) throw new FeedBackException("Failed to save feedback");
		return "Feedback added successfully! "+saveFeedback;
		}
		else throw new UserException("Invalid UserID");
			}


	public Feedback updateFeedback(@Valid Feedback feedback, String key) throws UserException, FeedBackException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add feedback");
		User user = userRepo.findById(loggedUser.getUserId()).orElseThrow(
				() -> new UserException("User with Id "+loggedUser.getUserId()+" not found"));
		if(user.getUserId() == loggedUser.getUserId()) {
			
		Feedback f = fbRepo.findById(feedback.getFeedbackId()).orElseThrow(
				() -> new FeedBackException("Feedback with Id "+feedback.getFeedbackId()+" does not exist. "));
		
		if(feedback.getComments() != null) f.setComments(feedback.getComments());
		if(feedback.getDriverRating() != null) f.setDriverRating(feedback.getDriverRating());
		if(feedback.getServiceRating() != null) f.setServiceRating(feedback.getServiceRating());
		if(feedback.getOverallRating() != null) f.setOverallRating(feedback.getOverallRating());
		Feedback update = fbRepo.save(f);
		
		return update;
		
		}else throw new UserException("Invalid User Id");
	}


	public List<Feedback> viewAllFeedback(String key) throws UserException, FeedBackException {

		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add feedback");
		
		User user = userRepo.findById(loggedUser.getUserId()).orElseThrow(
				() -> new UserException("User with Id "+loggedUser.getUserId()+" not found"));
		if(user.getUserId() == loggedUser.getUserId()) {
			List<Feedback> fb = fbRepo.findAll();
			
			if(!fb.isEmpty()) return fb;
			else throw new FeedBackException("Feedback not found");
		}else throw new UserException("Invalid User Id");
		
	}


	public Feedback viewFeedbackUsingId(Integer feedbackId, String key) throws UserException, FeedBackException {

		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add feedback");
		
		User user = userRepo.findById(loggedUser.getUserId()).orElseThrow(
				() -> new UserException("User with Id "+loggedUser.getUserId()+" not found"));
		if(user.getUserId() == loggedUser.getUserId()) {
			Feedback f = fbRepo.findById(feedbackId).orElseThrow(() -> new FeedBackException("Feedback with Id " + feedbackId + " does not exist"));
		return f;
		}else throw new UserException("Invalid User Id");
	
	}
	
	
	
}
