package com.exception;

public class Bclass {
   
	public void div(int a,int b) throws  ArithmeticException {
		
		int result =a/b;
		System.out.println("REsult"+ result);
	}
	
	
	public static void main(String[] args) {
		
		Bclass b=new Bclass();
		try {
		b.div(10, 0);
		}
		catch(ArithmeticException e) {
			System.out.println("exception->"+ e.getMessage());
		}
		
	}
}
