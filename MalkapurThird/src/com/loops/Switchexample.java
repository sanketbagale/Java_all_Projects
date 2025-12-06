package com.loops;

import java.util.Scanner;

public class Switchexample {

	public static void main(String[] args) {
		 
		 Scanner sc=new Scanner(System.in);
		 
//		 System.out.println("ENter age:");
//		 int age=sc.nextInt();
//		
//		 
//		 
//		 if(age>=18) {   //(20>10)
//			 System.out.println("eligible");
//		 }else {
//			 System.out.println("Not");
//		 }
		 
//		 System.out.println("Ente your marks:");
//		 int marks=sc.nextInt();
//		 
//		 if(marks>=90) {
//			 System.out.println("A Grade");
//		 }else if(marks>=80) {
//			 System.out.println("B grade");
//		 }else if(marks>=70) {
//			 System.out.println("C grade");
//		 }else if(marks>=60) {
//			 System.out.println("d grade");
//		 }else {
//			 System.out.println("fail");
//		 }
		 
		 
		 int amount=100;
		 int pass=1234;
		 int useramount=1;
		 
		 System.out.println("Enter your pass:");
		 int userpass=sc.nextInt();
		 if(pass==userpass) {   //1234==1234
			 System.out.println("Enter amount to add:");
			 useramount=sc.nextInt();
			 
			 if(useramount>0) {   // 0>0
				 
				 amount=amount+useramount;
				 System.out.println("Current amount is:"+amount);
			 }else {
				 System.out.println("Please enter amount greater than zero!!!");
			 }
			 
		 }else {
			 System.out.println("Invalid Pass!!!");
		 }
	}

}
