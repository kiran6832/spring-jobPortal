package com.example.zidio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zidio.entitys.Recruiter;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
	Optional<Recruiter> findByUserEmail(String email);

}
