package com.spk.StudentManagementSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spk.StudentManagementSystem.entity.Student;
import com.spk.StudentManagementSystem.service.StudentService;

import lombok.AllArgsConstructor;
@RestController
@AllArgsConstructor
@RequestMapping("/students")
@CrossOrigin("*")
public class StudentController {
	
	
	private StudentService studentService;
	
	@PostMapping
	public Student addStudent(@RequestBody Student s) {
		return studentService.addStudent(s);
	}
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}
	@DeleteMapping("/{id}")
	public String deleteStudentById(@PathVariable Long id) {
		return studentService.deleteStudentById(id);
	}
	@GetMapping
	public List<Student>getAll(Student s){
		return studentService.getAll(s);
	}
	@GetMapping("/searchByName")
	public List<Student>searchByName(@RequestParam String name){
		return studentService.searchByName(name);
	}
	@PutMapping("/update")
	public String updateStudent(@RequestParam Long id,@RequestBody Student newStd) {
		return studentService.updateStudent(id, newStd);
	}
	

}
