package com.tka.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.tka.dao.StudentDao;
import com.tka.entity.Student;

public class StudentService {

	StudentDao dao = null;

	public StudentService() {
		dao = new StudentDao();
	}

	public void addStudent(Student stud) {
		dao.addStudent(stud);
	}

	public Student getStudentById(int id) {
		return dao.getStudentById(id);
	}

	public List<Student> getAllStudents() {
		return dao.getAllStudents();
	}

	public List<Student> getStudentsByCourse(String courseName) {
		List<Student> allStudents = this.getAllStudents();
		List<Student> studentsByCourse = new ArrayList<>();
		for (Student student : allStudents) {
			if(student.getCourse().equals(courseName))
				studentsByCourse.add(student);
		}
		return studentsByCourse;
	}

	public List<Student> sortStudListByName() {
		List<Student> allStudents = this.getAllStudents();
		Comparator<Student> sortByNameComp = (s1, s2) -> 
		        s1.getName().compareToIgnoreCase(s2.getName());
		Collections.sort(allStudents, sortByNameComp);
		return allStudents;
	}

	public List<Student> sortStudListByPerDesc() {
		List<Student> allStudents = this.getAllStudents();
		Comparator<Student> sortByPerDescComp = 
		        (s1, s2) -> Double.compare(s2.getPer(), s1.getPer());

		Collections.sort(allStudents, sortByPerDescComp);
		return allStudents;
	}

}
