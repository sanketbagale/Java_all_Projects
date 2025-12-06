package com.loops;

import java.util.Scanner;

public class Switchcase2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter value of num1:");
		int num1=sc.nextInt();
		
		System.out.println("Enter value of num2:");
		int num2=sc.nextInt();

		System.out.println("1 for Add");
		System.out.println("2 for Sub");
		System.out.println("3 for Mul");
		System.out.println("4 for Div");
		System.out.println("5 for Mod");
		
		System.out.println("Enter your choice to perform operations:");
		int choice=sc.nextInt();
		
		switch (choice) {
		case 1: {
			
			System.out.println("Add of num1 and num2 is:"+(num1+num2));
			break;
		}
		case 2:{
			System.out.println("Sub of num1 and num2 is:"+(num1-num2));
			break;
		}
		case 3:{
			System.out.println("Mul of num1 and num2 is:"+(num1*num2));
			break;
		}
		case 4:{
			System.out.println("Div of num1 and num2 is:"+(num1/num2));
			break;
		}
		case 5:{
			System.out.println("Mod of num1 and num2 is:"+(num1%num2));
			break;
		}
		default:
			System.out.println("!!!Enter valid input!!!");
		}
	}

}
