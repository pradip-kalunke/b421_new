package com.tka;

import java.util.List;

import com.tka.controller.StudentController;
import com.tka.entity.Student;

public class StudentMgtSystemApp {

	public static void main(String[] args) {
		System.out.println("************Welcome************************\n\n");
		StudentController controller = new StudentController();

		Student stud = controller.createStudent();
		// controller.addStudent(stud);
		Student studById = controller.getStudentById(1);
		System.out.println("\nstudById > \n" + studById);

		System.out.println("\nAll Student List : ");
		List<Student> studList = controller.getAllStudents();
		studList.forEach(System.out::println);

		String courseName = "MBA";
		System.out.println("\nAll Student List By Course: "+ courseName);
		List<Student> studListByCourse = controller.getStudentsByCourse(courseName);
		studListByCourse.forEach(System.out::println);
		
		// sort emp by name , per
		System.out.println("\nSort Student List By Name: ");
		List<Student> sortStudListByName = controller.sortStudListByName();
		sortStudListByName.forEach(System.out::println);
		
		System.out.println("\nSort Student List By Per Desc : ");
		List<Student> sortStudListByPerDesc = controller.sortStudListByPerDesc();
		sortStudListByPerDesc.forEach(System.out::println);
		
		
		System.out.println("\n\n==============thanks=======================================");
	}
}
