package com.abstraction2;

public class Mthsimpl extends Maths {
     
	int a;
	int b;
	
	
	
	
	public Mthsimpl(int a, int b) {
		
		this.a = a;
		this.b = b;
	}

	@Override
	public void add() {
		
		System.out.println("Add of two num:"+(a+b));
	}

	@Override
	public void sub() {
		
		System.out.println("Sub of two num:"+(a-b));
	}

	@Override
	public void mul() {
		System.out.println("Mul of two num:"+(a*b));
		
	}

	@Override
	public void div() {
		System.out.println("div of two num:"+(a/b));
		
	}
  
}
