package com.example.college.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.college.entities.College;
import com.example.college.repo.CollegeRepository;

@Service
public class CollegeServiceImpl implements CollegeService {

	@Autowired
	private CollegeRepository collegeRepository;

	@Override
	public List<College> getAll() {
		
		return collegeRepository.findAll();
	}

	@Override
	public void save(College college) {
		
		collegeRepository.save(college);
		
		
	}
	
	
}
