package com.example.college.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.college.entities.College;
import com.example.college.service.CollegeService;

@Controller
public class CollegeController {
 
	@Autowired
	private CollegeService collegeService;
 
 
	@GetMapping("/")
	public String viewHome( Model model)
	{
		model.addAttribute("list", collegeService.getAll());
		model.addAttribute("college", new College());
		return "index";
	}
	
	@PostMapping("/save")
	public String saveCollege(@ModelAttribute College college)
	{
		collegeService.save(college);
		
		return "redirect:/";
		
	}
	
	
	
}
