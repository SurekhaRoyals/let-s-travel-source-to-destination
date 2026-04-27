package com.travel.main.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.BusException;
import com.travel.main.exception.ReservationException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Bus;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.Reservation;
import com.travel.main.model.User;
import com.travel.main.repository.BusRepository;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.ReservationRepository;
import com.travel.main.repository.UserRepository;

@Service
public class ReservationService {

	@Autowired
	private ReservationRepository reservationRepo;
	
	@Autowired
	private BusRepository busRepo;
	
	@Autowired
	private CurrentUserSessionRepository sRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	
	public Reservation addReservation(Integer busId, Reservation reservation, String key) throws UserException, BusException, ReservationException {
	
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add reservation");
		
		User user = userRepo.findById(loggedUser.getUserId()).orElseThrow(
				() -> new UserException("User with User ID "+ loggedUser.getUserId()+" does not exist")
				);
		
		Bus bus = busRepo.findById(busId).orElseThrow(() -> new BusException("Bus with ID "+busId+ " not found."));
		
		if(reservation.getSource().equalsIgnoreCase(bus.getRouteFrom()) || !reservation.getDestination().equalsIgnoreCase(bus.getRouteTo()))
			throw new ReservationException("Bus is not available for this route");
		
		if(bus.getAvailableSeats() <= 0) throw new ReservationException("Seats are not available");
		
		bus.setAvailableSeats(bus.getAvailableSeats() - 1);
		
		reservation.setReservationType("Online");
		reservation.setReservationStatus("Booked");
		reservation.setReservationTime(LocalTime.now().toString());
		reservation.setBus(bus);
		
		user.setReservation(reservation);
		return reservationRepo.save(reservation);
	}


	public @Nullable Reservation deleteReservation(Integer reservationId, String key) throws UserException, ReservationException {
		
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to add reservation");
		
		Optional<Reservation> opt = reservationRepo.findById(reservationId);
		if(opt.isPresent()) {
			Reservation existingReservation = opt.get();
			Optional<User> userId = userRepo.findById(loggedUser.getUserId());
			User currUser = userId.get();
			
			Bus bus = busRepo.findById(currUser.getReservation().getBus().getBusId()).orElseThrow(
					() -> new ReservationException("Bus with Id "+currUser.getReservation().getBus().getBusId()+" not found"));
					
					bus.setAvailableSeats(bus.getAvailableSeats()+1);
					currUser.setReservation(null);
					reservationRepo.delete(existingReservation);
					return existingReservation;
		}else throw new ReservationException("Reservation is not present eith this Reservation ID :"+reservationId);
	}


	public @Nullable Reservation viewReservationById(Integer reservationId, String key) throws UserException, ReservationException {
		
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to add reservation.");
		
		Optional<Reservation> opt = reservationRepo.findById(reservationId);
		if(opt.isPresent()) {
			if(loggedUser.getType().equalsIgnoreCase("Admin")) {
				Reservation reservation = opt.get();
				return reservation;
			}else {
				User u = userRepo.findById(loggedUser.getUserId()).orElseThrow(
						() -> new UserException("User with userId "+loggedUser.getUserId() + " does not exist"));
			
			if(u.getUserId() == loggedUser.getUserId()) {
				Reservation reservation = opt.get();
				return reservation;
			}else throw new UserException("Invalid User details, please login first");
		
			}
		} else throw new ReservationException("Reservation is not present with this Reservation ID :"+ reservationId);

	}


	public List<Reservation> viewAllReservations(String key) throws UserException, ReservationException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to add reservation.");
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			List<Reservation> reservation = reservationRepo.findAll();
		if(reservation.size() != 0) {
			return reservation;
		}else {
			throw new ReservationException("Reservation not found.");
		}
		
		}else {
			throw new ReservationException("Access denied");
		}
	}


	public List<Reservation> getAllReservationsByDate(LocalDate date, String key) throws UserException, ReservationException {
		
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to add reservation.");
		
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			List<Reservation> reservation = reservationRepo.findAll();
			List<Reservation> reservationByDate = new ArrayList<>();
			
			if (reservation.size() != 0) {

				for (Reservation s : reservation) {

					if (date.isEqual(s.getDateOfReservation())) {

						reservationByDate.add(s);
					}

				}

				if (reservationByDate.size() != 0) {

					return reservationByDate;
				} else {
					throw new ReservationException("No Reservation is available on this Date...");
				}

			} else {
				throw new ReservationException("No Reservation is available...!");
			}

		} else
			throw new ReservationException("Access Denied");

	}


	public Integer getCurrentUserReservationBusId() throws UserException {

		CurrentUserSession find = sRepo.findAll().get(0);
		if(find != null) {
			Integer userId = find.getUserId();
			User user = userRepo.findById(userId).orElseThrow(
					() -> new UserException("You are not loggedIn."));
		Reservation reservation = user.getReservation();
		if(reservation == null) throw new UserException("You have not booked any ticket!!");
		else {
			Bus bus = reservation.getBus();
			Integer busId = bus.getBusId();
			return busId;
		}
		}
		else throw new UserException("Please login first");
		
	}
}
