package com.jindal.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.jindal.entity.student;

@Component
public interface istudent extends JpaRepository<student, Long> {
	
List<student> findByPhoneStartingWith(String prefix) ;	

}
