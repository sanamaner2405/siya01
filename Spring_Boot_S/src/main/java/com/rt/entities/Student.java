package com.rt.entities;

public class Student {
	private int RollNo;
	private String Name;
	private float Marks;
	private String Address;
	public Student(int rollNo, String name, int marks, String address) {
		super();
		RollNo = rollNo;
		Name = name;
		Marks = marks;
		Address = address;
	}
	public int getRollNo() {
		return RollNo;
	}
	public void setRollNo(int rollNo) {
		RollNo = rollNo;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public float getMarks() {
		return Marks;
	}
	public void setMarks(int marks) {
		Marks = marks;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	@Override
	public String toString() {
		
		return "Roll No . : "+ RollNo+ ", Name. : " +Name+",Marks. : "+Marks+",Address. :"+Address;
	}

}
