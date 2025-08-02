package com.example.college.service;

import java.util.List;


import com.example.college.entities.College;


public interface CollegeService {

	 public List<College>  getAll();

	 public void save(College college);

}
