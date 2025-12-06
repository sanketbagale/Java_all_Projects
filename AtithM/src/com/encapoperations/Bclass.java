package com.encapoperations;

public class Bclass  extends Aclass{
	
	private int c;
	
	public Bclass() {
		// TODO Auto-generated constructor stub
	}

	public Bclass(int a, int b,int c) {
		super(a, b);
		this.c=c;
	}
	
	public void addOperation() {
		int result=getA()+getB()+c;
		System.out.println("Addition of three nmbers is : "+result);
	}
	
	

}
