package com.inheritance;

public class ClassB  extends ClassA{
   
	public void show() {
		System.out.println("Calling from ClassB");
	}
	
	public void sub(int a,int b) {
		System.out.println("Sub of two numbers is = "+(a-b));
	} 
}
