package com.codes;

public class Palindrom {

	public static void main(String[] args) {
		int num=101;
		int rev=0;
		int temp=num;
		
		while(num!=0) {
			int rem=num%10;
			rev=(rev*10)+rem;
			num=num/10;
		}
		
		if(temp==rev) {
			System.out.println("No is palindrom...");
		}else {
			System.out.println("Not palindrom...");
		}
		
		
		
	}

}
