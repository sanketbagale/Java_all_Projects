package com.control;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter num1 to perform operations:");
		int num1=sc.nextInt();
		
		
		System.out.println("Enter num2 to perform operations:");
		int num2=sc.nextInt();
		
		
		System.out.println("Enter 1 for add");
		System.out.println("Enter 2 for sub");
		System.out.println("Enter 3 for mul");
		System.out.println("Enter 4 for div");
		System.out.println("Enter your choice:");
		int choice=sc.nextInt();
	    switch (choice) {
		case 1: {
			System.out.println("addition of two number is:"+(num1+num2));
			break;
			  
		}
		
		case 2:{
			System.out.println(num1-num2);
			break;
		}
		case 3:{
			System.out.println(num1*num2);
			break;
			
		}
		case 4:{
			System.out.println(num1/num2);
			break;
		}
		default:
			System.out.println("invalid input");
			break;
		}

	}

}
