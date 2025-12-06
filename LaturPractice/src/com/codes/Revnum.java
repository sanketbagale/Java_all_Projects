package com.codes;

public class Revnum {

	public static void main(String[] args) {
		int num=112;
		int rev=0;
		while(num!=0) {
			int rem=num%10;
			    rev=(rev*10)+rem;
			    num=num/10;    
			
			
		}
		
		System.out.println("rev num is:"+rev);

	}

}
