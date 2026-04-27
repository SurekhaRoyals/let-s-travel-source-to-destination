package com.travel.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.main.model.Route;

public interface RouteRepository extends JpaRepository<Route, Integer>{

	public Route findByRouteFromAndRouteTo(String from, String to);
}
