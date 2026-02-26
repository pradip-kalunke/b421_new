package com.tka.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tka.config.MyDbConfg;
import com.tka.entity.Student;

public class StudentDao {

	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
	String query = "";

	public StudentDao() {
		con = MyDbConfg.getMyDbConnection();
	}

	public void addStudent(Student stud) {
		query = "insert into student values(?,?,?,?)";
		try {
			pst = con.prepareStatement(query);
			pst.setInt(1, stud.getSid());
			pst.setString(2, stud.getName());
			pst.setString(3, stud.getCourse());
			pst.setFloat(4, stud.getPer());
			int rows = pst.executeUpdate();
			System.out.println(rows + " rows inserted successful...");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public Student getStudentById(int reqId) {
		Student studById = new Student();
		query = "select * from student where sid =  ? ";
		try {
			pst = con.prepareStatement(query);
			pst.setInt(1, reqId);
			rs = pst.executeQuery();

			if (rs.next()) {
				studById.setSid(rs.getInt(1));
				studById.setName(rs.getString(2));
				studById.setCourse(rs.getString(3));
				studById.setPer(rs.getFloat(4));
				return studById;
			} else {
				System.out.println("Record NOT found......");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Student> getAllStudents() {
		query = "select * from student";
		List<Student> studList = new ArrayList<>();
		try {
			pst = con.prepareStatement(query);
			rs = pst.executeQuery();
			while (rs.next()) {
				Student stud = new Student();
				stud.setSid(rs.getInt(1));
				stud.setName(rs.getString(2));
				stud.setCourse(rs.getString(3));
				stud.setPer(rs.getFloat(4));
				studList.add(stud);
			}
			return studList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
