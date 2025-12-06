package com.controlstatements;

import java.util.Scanner;

public class IfelseIfelseex {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
//		System.out.println("Enter a marks to check gread");
//		int marks=sc.nextInt();
//		    //79
//		if(marks>=90) {
//			System.out.println("A gread");
//		}else if(marks>=80) {//79>=80
//			System.out.println("B gread");
//		}else if(marks>=70) {//79>=70
//			System.out.println("C gread");
//		}else if(marks>=60) {
//			System.out.println("D gread");
//		}else {
//			System.out.println("Fail");
//		}
//		
//	   
		int a=10;
		int b=20;
		System.out.println("1.add");
		System.out.println("2.Sub");
		System.out.println("ENter your choice:");
		
		int choice=sc.nextInt();
		
		switch (choice) {
		case 1: {
			    System.out.println("Addition of two number is:"+(a+b));
			    break;
		}
		case 2:{
			   System.out.println("Substraction of two number is:"+(a-b));
			   break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}
		
	}

}
