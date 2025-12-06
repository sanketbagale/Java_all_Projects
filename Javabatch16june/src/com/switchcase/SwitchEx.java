package com.switchcase;

import java.util.Scanner;

public class SwitchEx {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a value of a :");
		int a=sc.nextInt();
		
		System.out.println("Enter a value of b :");
		int b=sc.nextInt();
		
		System.out.println("1.Add");
		System.out.println("2.Sub");
		System.out.println("3.Mul");
		System.out.println("4.Div");
		System.out.println("5.Mod");
		
		System.out.println("Please enter you choice :");
		int choice=sc.nextInt();
		
        switch (choice) {
		case 1: {
			
			 System.out.println("add of two number is:"+ (a+b));
			 break;
			 
		}
		case 2: {
			
			 System.out.println("Sub of two number is:"+ (a-b));
			 break;
		}
		case 3: {
			
			 System.out.println("Mul of two number is:"+ (a*b));
			 break;
		}
		case 4: {
			
			 System.out.println("Div of two number is:"+ (a/b));
			 break;
		}
		case 5: {
			
			 System.out.println("Mod of two number is:"+ (a%b));
			 break;
		}
		
		default:
			//throw new IllegalArgumentException("Unexpected value: " + choice);
			System.out.println("Invalid input");
		}

	}

}
