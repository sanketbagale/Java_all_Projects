package com.practice;

import java.lang.System.Logger;
import java.util.Scanner;


public class UserInputs {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
		
//		System.out.println("Enter value of num1");
//		int num1=sc.nextInt();
//		
//		System.out.println("You entered value of num1 is: "+num1);
//		
//		sc.nextLine();
//		
//		
//		System.out.println("Enter your name: ");
//		String fname =sc.nextLine();
//		System.out.println(fname);
//		
//		
//		System.out.println("Enter again");
//	    String name=sc.next();
//	    System.out.println(name);
	    
		
		
//	    System.out.println("Enter float value");
//	    float f=sc.nextFloat();
//	    System.out.println(f);
//	    
//	    int  a=sc.nextInt();
//	    System.out.println(a);
		
		
		Scanner sc=new Scanner(System.in);
		//System.out.println("Enter a value of num : ");
		//int num=sc.nextInt();
//		System.out.println("Entered a string : ");
//		String str=sc.nextLine();
//		
//		String str1=sc.next();
//		
//		//System.out.println("Entered number is : "+num);
//		System.out.println("For nextLine- Entered string is : "+str);		
//		System.out.println("For next -Entered string is : "+str1);	
		System.out.println("Enter a value of num : ");
		int num=sc.nextInt();
		sc.nextLine();
		System.out.println("Entered a string : ");
			String str=sc.nextLine();
			
			System.out.println("For nextInt- Entered string is : "+num);		
			System.out.println("For nextLine -Entered string is : "+str);	
			
		sc.close();	
	}

}
