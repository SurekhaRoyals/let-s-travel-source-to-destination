package com.travel.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.main.exception.RouteException;
import com.travel.main.exception.UserException;
import com.travel.main.model.Route;
import com.travel.main.service.RouteService;

@RestController
@CrossOrigin("*")
@RequestMapping("/route")
public class RouteController {

	@Autowired
	private RouteService routeService;
	
	@PostMapping("/add/route")
	public ResponseEntity<Route> addRouteHandler(@RequestBody Route route, @RequestParam String key) throws RouteException, UserException{
		Route r = routeService.addRoute(route, key);
		return new ResponseEntity<Route>(r, HttpStatus.CREATED);
	}

	@PutMapping("/update")
	public ResponseEntity<Route> updateRoute(@RequestBody Route route, @RequestParam String key) throws RouteException, UserException{
		Route r = routeService.updateRoute(route, key);
		return new ResponseEntity<Route>(r, HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/delete/{routeId}")
	public ResponseEntity<Route> deleteRouteHandler(@PathVariable("routeId") Integer routeId, @RequestParam String key) throws RouteException, UserException{
		Route r = routeService.deleteRoute(routeId, key);
		return new ResponseEntity<Route>(r, HttpStatus.OK);
	}
	
	
	@GetMapping("/view/{routeId}")
	public ResponseEntity<Route> viewRouteHandler(@PathVariable("routeId") Integer routeId, @RequestParam String key) throws RouteException, UserException{
		Route r = routeService.viewRoute(routeId, key);
		return new ResponseEntity<Route>(r, HttpStatus.FOUND);
	}
	
	
	@GetMapping("/viewAll")
	public ResponseEntity<List<Route>> viewAllRoutesHandler(@RequestParam String key) throws RouteException, UserException{
		List<Route> r = routeService.viewAllRoute( key);
		return new ResponseEntity<List<Route>>(r, HttpStatus.FOUND);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
