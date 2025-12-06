package com.oops;

public class Methods {
   
	public int  add(int a ,int b) {
		int result=0;
		result=a+b;
		return result;
		
	}
	
	
	public static void main(String[] args) {
		
		Methods obj1=new Methods();
		System.out.println(obj1.add(10,20));
	}
	
}
