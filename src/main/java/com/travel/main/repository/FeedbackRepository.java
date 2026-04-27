package com.travel.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.main.model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer>{

}
