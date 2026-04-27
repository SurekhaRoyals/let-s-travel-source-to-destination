package com.travel.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.main.model.Bus;

public interface BusRepository extends JpaRepository<Bus, Integer>{

	public List<Bus> findByBusType(String busType);
}
