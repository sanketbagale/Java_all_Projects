package com.exception;

public class Arithmeticex {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int arr[]= {1,2,3,4,5};
		
		try {
		System.out.println("div of two num is :"+(a/b) );
		}
		catch(ArithmeticException e){
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		
		if(a>0) {
			System.out.println("Num is positive");
		}else {
			System.out.println("Num is negative");
		}
		
		
		System.out.println();
		
		try {
		for(int i=0;i<=arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println("even number is:" +arr[i]);
			}
			
		}
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	
		
		System.out.println("Hiii I want to execute...");
	}

}
