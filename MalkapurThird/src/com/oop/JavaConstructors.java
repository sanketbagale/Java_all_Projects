package com.oop;

public class JavaConstructors {
    
	int id;   //0
	String name; //null
	
	public JavaConstructors() {
		
	}
	
	public JavaConstructors(int id,String name) {
		this.id=id;
		this.name=name;
	}
	
	public void display() {
		System.out.println("ID is = "+id+" Name is= "+name);
	}
	
	public static void main(String[] args) {
		JavaConstructors jc=new JavaConstructors(101,"Omkar");
		jc.display();
	}
	
}
