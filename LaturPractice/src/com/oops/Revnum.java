package com.oops;

public class Revnum {
 
	
	 public int rev(int a) {
		 
		 int result=0;
		 while(a!=0) {
			 int mod=a%10;
			 result=(result*10)+mod;
			 a=a/10;
			 
			 
		 }
		 
		 return result;
	 }
	 
	 public static void main(String[] args) {
		
		 Revnum obj1=new Revnum();
		 int ret=obj1.rev(123);
		  
		 System.out.println(ret);
	}
}
