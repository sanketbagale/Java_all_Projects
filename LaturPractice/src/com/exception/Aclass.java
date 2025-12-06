package com.exception;

public class Aclass {

	public static void main(String[] args) {
		int age=17;
		
		if(age<=18) {
			throw new ArithmeticException("Not eligible to vote ");
		}
		else {
			System.out.println("Eligible to vote");
		}

	}

}
