package com.spk.StudentManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.spk.StudentManagementSystem.entity.Student;
import com.spk.StudentManagementSystem.exception.NotFoundException;
import com.spk.StudentManagementSystem.repository.StudentRepository;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class StudentService {
	
	
	private StudentRepository studentRepository;
	
	
	public Student addStudent(Student s) {
		return studentRepository.save(s);
	}
	
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElseThrow(()->new NotFoundException("Student","Id",id));
		
	}
	
	public String deleteStudentById(Long id) {
		Student s=studentRepository.findById(id).orElseThrow(()-> new NotFoundException("Student", "Id", id));
		studentRepository.delete(s);
		return "Student Information Deleted";
		
	}
	
	public List<Student>getAll(Student s){
		return studentRepository.findAll();
	}
	
	public List<Student>searchByName(String name){
		return studentRepository.findByName(name);
		
	}
	
	public String updateStudent(Long id,Student newStd) {
		Optional<Student> o=studentRepository.findById(id);
		
		if(o.isPresent()) {
			Student exStd=o.get();
			exStd.setName(newStd.getName());
			exStd.setGender(newStd.getGender());
			exStd.setDepartment(newStd.getDepartment());
			exStd.setDob(newStd.getDob());
			exStd.setEmail(newStd.getEmail());
			exStd.setPhone(newStd.getPhone());
			
			studentRepository.save(exStd);
			
			return "Student Data Updated";
		}
		return "Id Not Found";
	}
	
	

}
