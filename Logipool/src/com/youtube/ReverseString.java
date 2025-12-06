package com.youtube;

public class ReverseString {

	public static void main(String[] args) {
		
	  String name="sanket";
	  String rev=" ";
	  
	  for(int i=name.length()-1;i>=0;i--) {
		  rev=rev+name.charAt(i);
	  }
	  	
	  System.out.println("Before reverse string:"+name);
	  System.out.println("After reverse String:"+rev);
	}
}
