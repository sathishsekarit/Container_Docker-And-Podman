package com.java.docker.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.docker.feignclient.StudentsClientProxy;
import com.java.docker.model.Employee;
import com.java.docker.model.Student;

@RestController
public class Controller {

	@Autowired
	StudentsClientProxy studentClientProxy;
	
	@GetMapping("/")
	public String imHealthy() {
		return "{healthy:true}";
	}
	
	@GetMapping("/employeeList")
	public List<Employee> employeeList() {
		
		List<Student> students = studentClientProxy.studentsList();
		
		List<Employee> employees = new ArrayList<Employee>();
		
		students.stream().forEach(val -> {
			String[] valArr = getEmployeeDetails(val.getName());
			employees.add(new Employee.Builder(val.getId(), val.getName(), Integer.parseInt(valArr[0]) , valArr[1], valArr[2]).setDepartment(val.getDepartment())
					.setLocation(val.getLocation()).setPassingYear(val.getPassingYear()).build());
		});
		
		return employees;
	}

	public String[] getEmployeeDetails(String name) {
		switch (name) {
		case "Sathish Sekar": {
			return new String[] {"35", "Master Graduate", "India"};
		}
		case "Ajith Jerma": {
			return new String[] {"29", "Graduate", "India"};
		}
		case "Suresh": {
			return new String[] {"27", "Graduate", "India"};
		}
		case "Solomon Rojer": {
			return new String[] {"28", "Graduate", "India"};
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + name);
		}
	}
}
