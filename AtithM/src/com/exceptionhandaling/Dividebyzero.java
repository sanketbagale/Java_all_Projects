package com.exceptionhandaling;

public class Dividebyzero {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int a=10;
		int b=0;
		
		
		try {
		int c=a/b;
		}
		
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		
		
		if(a>=0) {
			System.out.println("Given number is positive ");
		}
		else {
			System.out.println("Given number is negative");
		}
		System.out.println();
		try {
		for(int i=0;i<=arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println("even numbers are:"+arr[i]);
				
			}
		}
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("I want to execute after for loop");
	  }
	


}
