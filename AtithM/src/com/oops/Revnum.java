package com.oops;

public class Revnum {
   
	
	
	public int revNumber(int num) {
		int rem;
		int rev=0;
		
		while(num!=0) {
			rem=num%10;
			rev=(rev*10)+rem;
			num=num/10;
			
		}
		
		return rev;
		//System.out.println(rev);
	}
	
	
	public static void main(String[] args) {
		Revnum obj1=new Revnum();
		System.out.println("reverse number is:"+ obj1.revNumber(123));
		//obj1.revNumber(123);
	}
}
