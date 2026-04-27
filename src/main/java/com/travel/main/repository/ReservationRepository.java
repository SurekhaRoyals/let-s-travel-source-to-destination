package com.travel.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.main.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Integer>{

}
