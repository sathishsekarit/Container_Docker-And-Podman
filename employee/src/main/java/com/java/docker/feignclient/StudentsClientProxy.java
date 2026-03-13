package com.java.docker.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.java.docker.model.Student;

@FeignClient(name="students-api", url="${STUDENTS_JAVA_SERVICE_HOST:http://localhost}:8083")
//@FeignClient(name ="Students", url="http://localhost:8083")
public interface StudentsClientProxy {

	@GetMapping("/studentsList")
	public List<Student> studentsList();
}
