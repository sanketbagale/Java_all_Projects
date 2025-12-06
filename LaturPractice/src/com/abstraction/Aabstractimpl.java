package com.abstraction;

public class Aabstractimpl extends Aabstract{
    
	int a;
	int b;
	@Override
	public void add(int a,int b) {
		System.out.println("Add of two num:"+(a+b));
		
	}

	@Override
	public void sub(int a,int b) {
		System.out.println("Sub of two num:"+(a-b));
	}

	@Override
	public void mul(int a,int b) {
		System.out.println("Mul of two num:"+(a*b));
		
	}

	@Override
	public void div(int a,int b) {
		System.out.println("div of two num:"+(a/b));
		
	}

}
