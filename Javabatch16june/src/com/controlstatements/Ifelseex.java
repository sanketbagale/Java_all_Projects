package com.controlstatements;

import java.util.Scanner;

public class Ifelseex {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter you name : ");
		String name=sc.nextLine();
		
		System.out.println("Enter your age :");
		int age=sc.nextInt();
		
		if(age>18) {
			System.out.println(name+" you are eligible to vote and your age is "+age);
		}else {
			System.out.println(name+" you are not eligible to vote .");
		}
		
		
	}

}
