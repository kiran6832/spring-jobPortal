package com.example.zidio.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zidio.entitys.Application;
import com.example.zidio.entitys.Job;
import com.example.zidio.entitys.Student;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudent(Student student);
    List<Application> findByJob(Job job);
    boolean existsByStudentAndJob(Student student, Job job);
}
