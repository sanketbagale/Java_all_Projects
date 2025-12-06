package com.oops;

public class Demo {
   
	int a;
	String str;
	
	public Demo() {
		// TODO Auto-generated constructor stub
		System.out.println("default contructor is called");
	}
	
	public Demo(int a,String str) {
		this.a=a;
		this.str=str;
		System.out.println("Parametatise constructor is called");
	}
	
	public void dispay() {
		System.out.println("I am in the demo class");
		
	}
	public void StringandInt() {
		System.out.println("Int value is: "+ a +" String is : "+ str);
	}
	
}
