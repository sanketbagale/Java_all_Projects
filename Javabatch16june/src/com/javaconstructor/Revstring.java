package com.javaconstructor;

public class Revstring {
   
	String str;
	
	public Revstring() {
		// TODO Auto-generated constructor stub
	}

	public Revstring(String str) {
		
		this.str = str;
	}
	
	public String revMethod() {
		String tempstr="";
		
		for(int i=str.length()-1;i>=0;i--) {
			tempstr=tempstr+str.charAt(i);
		}
		
		return tempstr;
	}
	
	
	
}
