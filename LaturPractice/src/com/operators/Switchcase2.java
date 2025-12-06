package com.operators;

import java.util.Scanner;

public class Switchcase2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter num1:");
		int num1=sc.nextInt();
		
		System.out.println("Enter num2:");
		int num2=sc.nextInt();
		
		System.out.println("Enter 1 for add:");
		System.out.println("Enter 2 for sub:");
		System.out.println("Enter 3 for mul:");
		System.out.println("Enter 4 for div:");
		System.out.println("Enter a choice:");
		
		int choice=sc.nextInt();
		
		switch (choice) {
		case 1: {
			System.out.println("Add of two number is:"+(num1+num2));
			break;
			
		}

		case 2: {
			System.out.println("Sub of two number is:"+(num1-num2));
			break;
			
		}case 3: {
			System.out.println("Mul of two number is:"+(num1*num2));
			break;
			
		}case 4: {
			System.out.println("Div of two number is:"+(num1/num2));
			break;
			
		}
		default:
			System.out.println("Invalid input!!");
		}
		

	}

}
