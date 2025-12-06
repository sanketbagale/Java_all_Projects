package com.javafirst;

public class AssignmentOperator {

	public static void main(String[] args) {
		
		
		//(+=,-=,*=,/=,%=)
		
		int num1=200;
		int num2=100;
		
		num1+=num2;   // num1=num1+num2 
		
		System.out.println("Add of two number is : "+num1);
		
		
		num1-=num2;   // num1=num1-num2 
		
		
      	System.out.println("sub of two number is:"+num1);
      	num1*=num2;
      	System.out.println("mul of two number is:"+num1);
      		
      	num1/=num2;
      	System.out.println("The Division is: "+num1);
      		
      		num1%=num2;
      		System.out.println("The modulus is: "+num1);
      		

	}

}
