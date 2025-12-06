package com.controlstatements;

import java.util.Scanner;

public class BankApp {

	public static void main(String[] args) {
		int pass=1234;
		int amount=1000;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  a  pass: ");
		int upass=sc.nextInt();
		
		if(pass==upass) {
			System.out.println("Enter amount to add: ");
			int camount=sc.nextInt();
			
			if(camount>0) {
				     
				   amount+=camount;   //amount=amount+camount ==>  1000=1000+100=1100
				   System.out.println("Current banalce is : "+amount);
				   
				   System.out.println("Enter amount to withdrawl");
				   double wamount=sc.nextDouble();
				   amount-=wamount; //amount=amount-wamount;
				   System.out.println("Current balance after withdrawl is :"+amount);
			}else {
				System.out.println("Please enter valid amount");
			}
			
			
		}else {
			System.out.println("Invalid Password");
		}

	}

}
