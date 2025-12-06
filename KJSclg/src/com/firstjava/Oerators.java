package com.firstjava;

import java.util.Scanner;

public class Oerators {

	public static void main(String[] args) {
		
		
		
//		System.out.println("Add of two numbers are : "+(a+b));
//		System.out.println("sub of two numbers are : "+(a-b));
//		System.out.println("mul of two numbers are : "+(a*b));
//		System.out.println("div of two numbers are : "+(a/b));
//		System.out.println("mod of two numbers are : "+(a%b));
		
		//Unary operators
		
		//pre-increment
		//System.out.println(++a);
		//System.out.println(a++);
		
		//Pre and post decrement 
		
		//System.out.println(--a); //pre-dec
		//System.out.println(a--);  //post-dec
		//System.out.println(--a); 
           
		//Assignment operators (+=,-=.*=,/=,%=)
//		int a =20;
//		int b =10;
//		System.out.println(a+=b);   //(a=a+b)
//		System.out.println(a);
//		System.out.println(b);
		
		//Relational operators (==,!=,<,<=,>,>=)
		
//		int a =20;
//		int b=10;
//		boolean c=false;
//		
//		 //System.out.println((a>b)  && (a>b));
//		 System.out.println(!c);
//		int age=25;
//		if(age>=18) {
//			System.out.println("adult");
//		}
//		else {
//			System.out.println("Not adult");
//		}
		
//		int marks=90;
//		if(marks>=90) {
//			System.out.println("A grade");
//		}else if(marks >=60) {
//			System.out.println("B grade");
//		}else if(marks >=40) {
//			System.out.println("C grade");
//		}
//		else {
//			System.out.println("false");
//		}
		
		//Switch
//		int a=20;
//		int b=10;
//		Scanner sc=new Scanner(System.in);
//		System.out.println("1. add");
//		System.out.println("2. add");
//		
//		System.out.println("Enter your choice to perform operations: ");
//		int choice=sc.nextInt();
//		switch (choice) {
//		case 1: {
//		   System.out.println("Add of two numbers are :"+(a+b));
//		   break;
//		}
//		case 2: {
//			   System.out.println("Sub of two numbers are :"+(a-b));
//			   break;
//			}
//		default:
//			System.out.println("***Invalid input***");
//		}
//		
		
		String name="sanket";
		String temp=" ";
		for(int i=name.length()-1;i>=0;i--) {
			temp=temp+name.charAt(i);
			
		}
		System.out.println("rev string is: "+temp);
		
	}

}
