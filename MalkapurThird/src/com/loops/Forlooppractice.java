package com.loops;

import java.util.Scanner;

public class Forlooppractice {

	public static void main(String[] args) {
		
		//factorial 
		
	  Scanner sc=new Scanner(System.in);
//	  int num=sc.nextInt();
//	  int fact=1;
//	  for(int i=1;i<=num;i++) {
//		  fact=fact*i;
//	  }
//	  System.out.println("factorial of "+num+" is :"+fact);
		
		//Reverse number   123-->321
		
//		System.out.println("ENter number to reverse:");
//		int num=sc.nextInt(); //123
//		int temp=num;   //temp=123
//		int rev=0;
//		while(num!=0) {   //(0!=0) num=0
//			int mod=num%10;
//			    rev=(rev*10)+mod;
//			    num=num/10;    
//			
//		}
//		
//		System.out.println("Reverse number is :"+rev);
//		
//		
//		//pallindrom number    if(111==111) else(not)
//		if(temp==rev) {  //(123==321) =f
//			System.out.println("PAllindrom");
//		}else {
//			System.out.println("Not pallindrom");
//		}
//		
	  
	  // Swapping of two numbers using third var.
	  
//	  int a=100;
//	  int b=50;
//	  System.out.println("Before Swapping a= "+ a+" and b= "+ b );
//	  int temp=a;  //temp=100
//	  a=b;         //a=50
//	  b=temp;      //b=100;
//	  
//	  System.out.println("Swapping of two number a= "+ a +" and b= "+b);
	  
	
	  
	  
	  // Swapping of two numbers without using third var.
      
	  
	  int a=100;
	  int b=50;
	  System.out.println("Before Swapping a= "+ a+" and b= "+ b );
	  a=a+b; // a=100+50=150;
	  b=a-b; // b=150-50=100; b=100
	  a=a-b; // a=150-100=50; a=50
	  System.out.println("Swapping of two number a= "+ a +" and b= "+b);
	  
	  
	
	}

}

