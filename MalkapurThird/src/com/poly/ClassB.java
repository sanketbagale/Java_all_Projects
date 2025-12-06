package com.poly;

public class ClassB extends ClassA {
   
	@Override
	public void add(int a, int b) {
		// TODO Auto-generated method stub
		super.add(a, b);
		System.out.println("Sub is : "+(a-b));
	}
}
