package com.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.model.Student;
import com.springboot.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	 @Autowired
	    private StudentService service;

	    // CREATE
	    @PostMapping
	    public Object saveStudent(@RequestBody Student student) {
	        return service.saveStudent(student);
	    }

	    // READ ALL
	    @GetMapping
	    public Object getAllStudents() {
	        return service.getAllStudents();
	    }

	    // READ BY ID
	    @GetMapping("/{id}")
	    public Object getStudent(@PathVariable Long id) {
	        return service.getStudentById(id);
	    }

	    // SEARCH
	    @GetMapping("/search")
	    public Object searchStudents(
	            @RequestParam(required = false) String department,
	            @RequestParam(required = false) Integer year) {

	        return service.searchStudents(department, year);
	    }

	    // UPDATE
	    @PutMapping("/{id}")
	    public Object updateStudent(
	            @PathVariable Long id,
	            @RequestBody Student student) {

	        return service.updateStudent(id, student);
	    }

	    // DELETE
	    @DeleteMapping("/{id}")
	    public Object deleteStudent(@PathVariable Long id) {
	        return service.deleteStudent(id);
	    }

}
