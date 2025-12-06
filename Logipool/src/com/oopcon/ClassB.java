package com.oopcon;

public class ClassB extends ClassA{
 
	
	public void diplayB() {
		System.out.println("I am in the B class ");
		
	}
	
	@Override
	public void displayA() {
		// TODO Auto-generated method stub
		super.displayA();
		System.out.println("I am calling A class method form B class ");
		
	}
	
}
