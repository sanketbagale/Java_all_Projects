package com.operators;

import java.util.Scanner;

public class Ifelse {

	public static void main(String[] args) {
		
           Scanner sc=new Scanner(System.in);
//           
//           System.out.println("Enter a number:");
//           int num=sc.nextInt();
//           System.out.println("Given number is:" + num);
//           
//           System.out.println("Enter a string ");
//           String name=sc.next();
//           System.out.println("String is:"+ name);
//           
//           
//           System.out.println("Enter full  String:");
//           String fullname=sc.nextLine();
//           System.out.println("Full String is:" + fullname);
//         
           System.out.println("Enter grade:");
           int g=sc.nextInt();
           
           if(g>=90) {
        	   System.out.println("Grade A");
           }else if(g>=80) {
        	   System.out.println("Grade B");
           }else if(g>=70) {
        	   System.out.println("Grade c");
           }else if( g>=35) {
        	   System.out.println("Grade d");
           }else {
        	   System.out.println("Fail");
           }
           
           
           
	}

}
