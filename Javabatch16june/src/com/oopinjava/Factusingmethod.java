package com.oopinjava;

public class Factusingmethod {
   
	
	public long Numberfact(long j) {
		
		long fact=1;
		for(int i=1;i<=j;i++) {
			fact=fact*i;
		}
		
		
		return fact;
		
	}
}
