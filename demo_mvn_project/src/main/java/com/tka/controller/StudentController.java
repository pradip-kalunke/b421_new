package com.tka.controller;

import java.util.List;

import com.tka.entity.Student;
import com.tka.service.StudentService;

public class StudentController {
	StudentService service = null;

	public StudentController() {
		service = new StudentService();
	}

	public Student createStudent() {
		// scanner code....
		Student s = new Student(5, "Akki", "MA", 88.7f);
		return s;
	}

	public void addStudent(Student stud) {
		service.addStudent(stud);
	}

	public Student getStudentById(int id) {
		return service.getStudentById(id);
	}

	public List<Student> getAllStudents() {
		return service.getAllStudents();

	}

	public List<Student> getStudentsByCourse(String courseName) {
		return service.getStudentsByCourse(courseName);
	}

	public List<Student> sortStudListByName() {
		return service.sortStudListByName();
	}

	public List<Student> sortStudListByPerDesc() {
		return service.sortStudListByPerDesc();
	}

}
