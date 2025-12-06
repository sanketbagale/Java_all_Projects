package com.oops;

public class Rparam {
    int addition=0; 
	public int add(int a,int b) {
		addition=a+b;
		return addition;
	}
	
	
	public static void main(String[] args) {
		
		
		Rparam obj3=new Rparam();
		System.out.println("Addition of two numbers is:"+obj3.add(10,10));
		
	}

}
