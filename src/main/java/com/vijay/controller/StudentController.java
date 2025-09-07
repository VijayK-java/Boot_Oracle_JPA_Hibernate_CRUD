package com.vijay.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.model.Student;
import com.vijay.repo.StudentRepo;

@RestController
@RequestMapping("/api/v1")
public class StudentController {
	
	@Autowired
	private StudentRepo repo;
	
	//get record of all student
	@GetMapping(path = "/students" , produces = {"application/xml"})
	public List<Student> getAllStudent(){
		return repo.findAll();
	}
	
	//Get record of student base on id
	@GetMapping(path = "/student/{id}" , consumes = {"application/json"})
	public Optional<Student> getStudentById(@PathVariable(value = "id") Integer id){
		return repo.findById(id);
	}

	//add student record
	@PostMapping(path = "/student" , consumes = {"application/json"})
	public Student createStudent(@RequestBody Student student) {
		return repo.save(student);
	}
	
	//update record of student
	@PutMapping(path = "student/{id}" , consumes = {"application/json"})
	public Student updateOrSaveStudent(@RequestBody Student student) {
		return repo.save(student);
	}
	
	//Deleting student record
	@DeleteMapping("/student/{id}")
	public String deleteStudent(@PathVariable (value = "id") Integer id ) {
		Student s = repo.getOne(id);
		repo.delete(s);
		return "Deleted...!!!";
	}
}






