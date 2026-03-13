package com.java.docker.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.docker.model.Student;

@RestController
public class Controller {
	
	@GetMapping("/")
	public String imHealthy() {
		return "{healthy:true}";
	}

	@GetMapping("/studentsList")
	public List<Student> studentsList(){
		List<Student> students = new ArrayList<Student>();
		students.add(new Student(1, "Sathish Sekar", "Information Technology", 2015, "Chennai, India"));
		students.add(new Student(1, "Ajith Jerma", "Electrical and Electronics Engineering", 2019, "Chennai, India"));
		students.add(new Student(1, "Suresh", "Computer Science Engineering", 2019, "Chennai, India"));
		students.add(new Student(1, "Solomon Rojer", "Mechanical Engineering", 2018, "Trichy, India"));
		
		return students;
	}
}
