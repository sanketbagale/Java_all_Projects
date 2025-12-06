package com.inheritance;

public class Student extends Person{
   
	int rollNumber;
	int marks;
	
	public Student() {
		
	}
	
	public Student(String name,int age,int rollNumber,int marks) {
		super(name, age);
		this.rollNumber=rollNumber;
		this.marks=marks;
	}
	
	public void Studentinfo() {
		System.out.println("rollNumber : "+rollNumber);
		System.out.println("Marks : "+marks);
	}
}
