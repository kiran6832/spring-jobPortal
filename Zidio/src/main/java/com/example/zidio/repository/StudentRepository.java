package com.example.zidio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zidio.entitys.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	Optional<Student> findByUserEmail(String email);
	Student findByUserId(Long id);

}
