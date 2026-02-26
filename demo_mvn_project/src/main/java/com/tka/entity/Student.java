package com.tka.entity;

public class Student {

	private int  sid;
	private String name;
	private String course;
	private float per;

	public Student() {
	}
 

	public int getSid() {
		return sid;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCourse() {
		return course;
	}


	public void setCourse(String course) {
		this.course = course;
	}


	public float getPer() {
		return per;
	}


	public void setPer(float per) {
		this.per = per;
	}


	public Student(int sid, String name, String course, float per) {
		super();
		this.sid = sid;
		this.name = name;
		this.course = course;
		this.per = per;
	}


	@Override
	public String toString() {
		return "Student [id=" + sid + ", name=" + name + ", course=" + course + ", per=" + per + "]";
	}

	
	
}
