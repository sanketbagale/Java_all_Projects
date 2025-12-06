package com.practice;

import java.util.Scanner;

public class ArithOp {

	public static void main(String[] args) {
		
//		int num1=100;
//		int num2=50;
//		
//		System.out.println("Add of two number is= "+ (num1+num2));
//		System.out.println("Sub of two number is= "+(num1-num2));
//		System.out.println("Mul of two number is= "+(num1 * num2));
//		System.out.println("Sub of two number is= "+(num1/num2));
//		System.out.println("Mod of two number is= "+(num1%num2));
		
		
		
//		System.out.println(a++);   //11
//		System.out.println(a--);   //a=11
//		System.out.println(a++);
//		System.out.println(--a);
//		System.out.println(++a);	
//		System.out.println(a);
		
		
//		System.out.println(a++);   //11
//		System.out.println(++a);   //a=11
//		System.out.println(--a);
//		System.out.println(a--);
//		System.out.println(a);
		
//		int a=20;
//		int b=10;
//		
//		System.out.println("Add and assign : "+(a+=b));  // a=a+b
//		System.out.println("Sub and assign : "+(a-=b));  // a=a-b
//		System.out.println("Mul and assign : "+(a*=b));  // a=a*b
//		System.out.println("Div and assign : "+(a/=b));  // a=a/b
//		System.out.println("Mod and assign : "+(a%=b));  // a=a%b
//		System.out.println(b+=a); //b=b+a;
		
		
		
//		int a=20;
//		int b=20;
       
		//System.out.println(a>b); //t  20>10
		  //20>10
//		if(a>b) {
//			
//			System.out.println("a is greater than b");
//			
//		}
//		else {
//			System.out.println("a is less than b");
//		}
//		
//		System.out.println(a!=b);  //20!=10 ==T  //20!=20    20==10 =>F
//		System.out.println(a==b);  //20==20 =>T
		
		
//		int pass=1234;
//		if(pass==123) {
//			System.out.println("Login");
//		}else {
//			System.out.println("Invalid input");
//		}
		Scanner sc=new Scanner(System.in);
//		int age=sc.nextInt();
//		sc.nextLine();
//		String name=sc.nextLine();
//		if(age>=18) {
//			System.out.println(name + " you are eligible to vode ");
//			
//		}else {
//			System.out.println(name +" you are not eligible to vote");
//		}
//		int amount=1000;
//		int damount=1;
//		String pass="Pass@123";
//		System.out.println("Enter Your Pass: ");
//		String UserPass=sc.nextLine();
//		
//		if(pass.equals(UserPass)) {
//			System.out.println("Enter amount to deposit: ");
//			if(damount>0) {
//				
//				 damount=sc.nextInt();
//				 amount+=damount;
//				 System.out.println("Current Balance: "+amount);
//			}else {
//				System.out.println("Enter valid amount");
//			}
//		}else {
//			System.out.println("Invalid Password!!!");
//		}
		
		boolean b1=true;
		boolean b2=false;
		  // t          f
		if(b1==true && b2==true) {  //true && flse=flse   //	Logical and
			System.out.println("Both are true..");
		}else {
			System.out.println("Both are not true");
		}
		
		boolean b3=true;
		boolean b4=false;
		  // t          f
		if(b1==true || b2==true) {  //true || flse=true //Logical or
			System.out.println("Both are true..");
		}else {
			System.out.println("Both are not true");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		sc.close();
	}

	

}
