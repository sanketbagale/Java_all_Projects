package com.polymorphism;

public class Overloading {
  
	public void add(int a,int b) {
		System.out.println("Add of a and b is: "+(a+b));
	}
	
	public void add(int a,int b,int c) {
		System.out.println("Add of a,b,c is :"+(a+b+c));
	}
	
	
	public static void main(String[] args) {
	
         Overloading obj1=new Overloading();
         obj1.add(10, 20);
         obj1.add(10,20,30);
	}

}
