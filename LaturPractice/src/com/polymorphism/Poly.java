package com.polymorphism;

public class Poly {
   
	
	public void add(int a,int b) {
		System.out.println(" addition of a and b is :"+ (a+b));
	}
	
	public void add(int a,int b,int c) {
		System.out.println(" addition of a,b,c is:"+ (a+b+c));
	}
	
	
	public static void main(String[] args) {
		Poly p=new Poly();
		p.add(50, 50);
		p.add(50, 50, 50);
	}
}
