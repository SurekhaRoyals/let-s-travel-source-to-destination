package com.travel.main.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.main.exception.RouteException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Bus;
import com.travel.main.model.CurrentUserSession;
import com.travel.main.model.Route;
import com.travel.main.repository.CurrentUserSessionRepository;
import com.travel.main.repository.RouteRepository;

@Service
public class RouteService {

	@Autowired
	private RouteRepository routeRepo;
	
	@Autowired
	private CurrentUserSessionRepository sRepo;
	
	
	public Route addRoute(Route route, String key) throws UserException, RouteException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to add route");
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			Route newRoute = routeRepo.findByRouteFromAndRouteTo(route.getRouteFrom(), route.getRouteTo());
		
		if(newRoute != null) throw new RouteException(
				"Route from : "+route.getRouteFrom()+" to "+route.getRouteTo()+" already exists.");
		List<Bus> busList = new ArrayList<>();
		
		route.setBuses(busList);
		return routeRepo.save(route);
		
		
		}else throw new UserException("Access denied");
	}


	public Route updateRoute(Route route, String key) throws UserException, RouteException {

		CurrentUserSession loggedUser = sRepo.findByUuid(key);
		if(loggedUser == null) throw new UserException("Please provide a valid key to update Route");

		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			Optional<Route> opt = routeRepo.findById(route.getRouteId());
		
		if(opt.isPresent()) {
			Route existingRoute = opt.get();
			if(!existingRoute.getBuses().isEmpty()) throw new RouteException("Cannot update Route! Already buses are scheduled for this route");
		
		
		if(route.getDistance() != null) existingRoute.setDistance(route.getDistance());
		if(route.getRouteFrom() != null) existingRoute.setRouteFrom(route.getRouteFrom());
		if(route.getRouteTo() != null) existingRoute.setRouteTo(route.getRouteTo());
		
		Route saveDetails = routeRepo.save(existingRoute);
		
		return saveDetails;
		
		}else throw new RouteException("No route exist to udate. Please save the route first");
		
		}else throw new UserException("Access denied");
	}


	public Route deleteRoute(Integer routeId, String key) throws UserException, RouteException {
		
		CurrentUserSession loggedUser = sRepo.findByUuid(key);

		if(loggedUser == null) throw new UserException("Please provide a valid key to delete route");
		
		if(loggedUser.getType().equalsIgnoreCase("Admin")) {
			Optional<Route> opt = routeRepo.findById(routeId);
			
			
			if(opt.isPresent()) {
				Route route = opt.get();
				
				if(!route.getBuses().isEmpty()) throw new RouteException("Cannot delete route! Already buses are scheduled for this route");
			routeRepo.delete(route);
			
			return route;
			}else throw new RouteException("No route found on this "+routeId+" id");
			
		}
		
		throw new UserException("Access denied");
	}


	public Route viewRoute(Integer routeId, String key) throws UserException, RouteException {
		CurrentUserSession loggedUser = sRepo.findByUuid(key);

		if(loggedUser == null) throw new UserException("Please provide a valid key to delete route");

		Optional<Route> opt = routeRepo.findById(routeId);
		
		if(opt.isPresent()) {
			return opt.get();
		}else throw new RouteException("No route found on this "+routeId+" id");
		
	}


	public List<Route> viewAllRoute(String key) throws UserException, RouteException {

		CurrentUserSession loggedUser = sRepo.findByUuid(key);

		if(loggedUser == null) throw new UserException("Please provide a valid key to delete route");

		List<Route> routeList = routeRepo.findAll();
		if(routeList.size() != 0) return routeList;
		else throw new RouteException("Route list is empty");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
