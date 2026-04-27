package com.travel.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.BusException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Bus;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.Route;
import com.travel.main.repository.BusRepository;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.RouteRepository;

@Service
public class BusService {
	
	@Autowired
	private BusRepository busRepository;
	
	
	@Autowired
	private CurrentUserSessionRepository sRepository;
	
	@Autowired
	private RouteRepository routeRepository;
	 


	public Bus addBus(Bus bus, String key) throws BusException, UserException{
		CurrentUserSession loggedUser = sRepository.findByUuid(key);		
		
		if(loggedUser == null) throw new UserException("Please provide a valid key to add Bus");
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {

			Route route = routeRepository.findByRouteFromAndRouteTo(bus.getRouteFrom(), bus.getRouteTo());
			if(route != null) {
				if(route.getBuses().contains(bus)) {
					throw new BusException("Bus already exists.");
				}
				route.getBuses().add(bus);
				bus.setRoute(route);
				return busRepository.save(bus);
			}else throw new BusException("Cannot find the route for adding bus!");
			
		}
		else throw new UserException("Unauthorized Access! Only admins have permission to add buses");

		
	}


	public Bus updateBus(Bus bus, String key) throws BusException, UserException{
		
		CurrentUserSession loggedInUser = sRepository.findByUuid(key);
		if(loggedInUser == null) throw new UserException("Please provide a valid key to update Bus");
		if(loggedInUser.getType().equalsIgnoreCase("Admin")) {
			Optional<Bus> busId = busRepository.findById(bus.getBusId());
			if(busId.isPresent()) {
				Bus details = busId.get();
				
				Route route = routeRepository.findByRouteFromAndRouteTo(details.getRouteFrom(),  details.getRouteTo());
			
				if(bus.getRouteFrom() != null & bus.getRouteTo() != null) {
					 route = routeRepository.findByRouteFromAndRouteTo(details.getRouteFrom(),  details.getRouteTo());
				
					 if(route == null) throw new BusException("Invalid route details");
				}
			
//				setting the bus details
				
				if(bus.getArrivalTime() != null) details.setArrivalTime(bus.getArrivalTime());
				if(bus.getAvailableSeats() != null) details.setAvailableSeats(bus.getAvailableSeats());
				if(bus.getBusName() != null) details.setBusName(bus.getBusName());
				if(bus.getBusType() != null) details.setBusType(bus.getBusType());
				if(bus.getDepartureTime() != null) details.setDepartureTime(bus.getDepartureTime());
				if(bus.getDriverName() != null) details.setDriverName(bus.getDriverName());
				if(bus.getRouteFrom() != null) details.setRouteFrom(bus.getRouteFrom());
				if(bus.getRouteTo() != null) details.setRouteTo(bus.getRouteTo());
				if(bus.getSeats() != null) details.setSeats(bus.getSeats());
				
				Bus updated = busRepository.save(details);
				route.getBuses().add(updated);
				route.getBuses().remove(bus);
				return updated;
			
			}
			throw new BusException("Bus with id "+bus.getBusId()+" does not exist");
		
			
		}else throw new UserException("Unauthorized Access! Only admin have permissions to make changes");
	}
	



	public Bus deleteBus(Integer busId, String key) throws BusException, UserException{

		CurrentUserSession loggedInUser = sRepository.findByUuid(key);
		
		if (loggedInUser == null) {
			throw new UserException("Please provide a valid key to delete Bus");
		}
		if (loggedInUser.getType().equalsIgnoreCase("Admin")) {
			Optional<Bus> opt = busRepository.findById(busId);
			if (opt.isPresent()) {
				Bus exbus = opt.get();
				
				if(exbus.getAvailableSeats() != exbus.getSeats()) throw new BusException("Cannot delete, bus is already scheduled");
				
				busRepository.delete(exbus);
				return exbus;
		
			}
			throw new BusException("Bus doesn't exist with this "+busId+" id");
	}else throw new UserException("Unauthorized Access! Only Admin can delete Bus");
	}


	public Bus viewBus(Integer busId, String key) throws BusException, UserException{
		CurrentUserSession loggedInUser = sRepository.findByUuid(key);
		
		if (loggedInUser == null) {
			throw new UserException("Please provide a valid key to view Bus");
		}
			Optional<Bus> opt = busRepository.findById(busId);
			if (opt.isPresent()) {
				Bus exbus = opt.get();	
		
		return exbus;
			}
		
        throw new BusException("Bus doesn't exist with this "+busId+" id");
	}


	public List<Bus> viewBusByType(String busType, String key) throws BusException, UserException {
		
		CurrentUserSession loggedInUser = sRepository.findByUuid(key);
		
		if (loggedInUser == null) {
			throw new UserException("Please provide a valid key to view buses");
		}
		
		List<Bus> busesList = busRepository.findByBusType(busType);
		if(busesList.size() == 0) {
			throw new BusException("Bus list is empty");
		}
		return busesList;
	}


	public List<Bus> viewAllBuses(String key) throws UserException, BusException {
		CurrentUserSession loggedInUser = sRepository.findByUuid(key);
		if (loggedInUser == null) {
			throw new UserException("Please provide a valid key to view buses");
		}

		List<Bus> list = busRepository.findAll();
		if(list.size() == 0) throw new BusException("Bus list is empty");
		return list;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
