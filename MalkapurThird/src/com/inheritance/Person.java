package com.inheritance;

public class Person {
   
	String name;//om
	int age;
	
	public Person() {
		
	}
	
	public Person(String name,int age) {
		this.name=name;//om
		this.age=age;
		
	}
	
	public void Personinfo() {
		System.out.println("Name : "+ name);
		System.out.println("Age : "+ age);
	}
}
