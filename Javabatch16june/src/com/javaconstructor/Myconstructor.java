package com.javaconstructor;

public class Myconstructor {
   
	int id;
	String name;
	double salary;
	
	public Myconstructor() {
		
	}
	
	public Myconstructor(int id,String name,double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public Myconstructor(Myconstructor m) {
		this.id=m.id;
		this.name=m.name;
		this.salary=m.salary;
	}
	
	public void display() {
		System.out.println("id="+id+"\nname="+name+"\nsalary="+salary);
	}
}
