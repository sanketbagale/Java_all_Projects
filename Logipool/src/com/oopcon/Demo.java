package com.oopcon;

public class Demo {
    
	int age;
	String name;
	
	public Demo() {
		// TODO Auto-generated constructor stub
		System.out.println("I am in the default con");
	}
	public Demo(int age,String name) {
		this.age=age;
		this.name=name;
		System.out.println("I am in the parameterise con");
	}
	
	public void display() {
		System.out.println("Age is :" + age + " Name is: "+name);
		
	}
}
