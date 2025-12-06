package com.poly;

public class Main {

	public static void main(String[] args) {
		
//     ClassA a=new ClassA();           //Compile-time Polymorphism (Method Overloading)

//     a.add(100, 50);
//     a.add(100, 100, 100);
		
	   ClassA a=new ClassB();         //Runtime Polymorphism (Method Overriding)

	   a.add(100, 50);
	   
	}

}
