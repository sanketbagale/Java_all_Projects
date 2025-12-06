package com.encapsulation;

public class Bclass extends Aclass{
  
	int c;
	
	public Bclass() {
		// TODO Auto-generated constructor stub
	}

	public Bclass(int a, int b,int c) {
		super(a, b);
		this.c=c;
		
	}
	
	public void displayB() {
		int result=getA()+getB()+c;
		System.out.println(result);
	}
	
	
}
