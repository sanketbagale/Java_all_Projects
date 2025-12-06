package com.prac;

import java.util.Scanner;

public class Hello {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
//		System.out.println("Enter age:");
//		int age=sc.nextInt();
//		
//		if(age>=18) {
//			System.out.println("Elegible to vote!!!");
//		}else {
//			System.out.println("Not eligible to vote!!!");
//		}
		
		//nested if  ---if inside is called as nested if
		
//		int DBpass=1234;
//		int amount=100;
//		System.out.println("Enter yout pass:");
//		int userpass=sc.nextInt();
//		int entamount=1;
//		
//		if(DBpass==userpass) {
//			if(entamount>0) {
//				System.out.println("Enter amount to add");
//				entamount=sc.nextInt();
//				amount=amount+entamount;
//				System.out.println("Amount added successfully");
//				System.out.println("New Amount is = "+amount);
//			}
//		}else {
//			System.out.println("Invalid pass--Please enter valid pass key!!");
//		}
//		
//		int i = 0; 
//		while(i < 3); 
//		{ 
//			System.out.println(i);
//			i++;
//			}
		
//		int num=10;
//		int num1=14;
//		System.out.println(num>num1?"num is greater":"Num1 is greater");
		
		//fact number
//		int a=5;
//		int fact=1;
//		for(int i=1;i<=5;i++) {
//			fact=fact*i;
//		}
//		System.out.println(fact);
		
		
		//prime number
		
//		int num=7;
//		int flag=0;
//		
//		for(int i=2;i<num;i++) {
//			
//			if(num%i==0) {
//				flag=1;
//				System.out.println("Hii");
//				break;
//				
//				
//			}
//		}
//		
//		if(flag==1) {
//			System.out.println("Not Prime");
//		}else {
//			System.out.println("Prime");
//		}
		
		
		int a=100;
		int b=50;
		System.out.println("Before swaping: a="+a +" & b="+b);
		
		a=a+b; //a=100+50=150
		b=a-b; //150-50=100
		a=a-b; //150-100=50
		System.out.println("after swaping: a="+a +" & b="+b);
		
		
		
		
	}

}
