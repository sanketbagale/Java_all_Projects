package com.loops;

import java.util.Scanner;

public class Dowhileloop {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String temp="Y";
      do {  
    	  
    	
		System.out.println("1.Add");
		System.out.println("2.Sub");
		System.out.println("3.Exit");
		
		System.out.println("Enter value for num1:");
		int num1=sc.nextInt();
		System.out.println("Enter value for num2:");
		int num2=sc.nextInt();
		
		
		System.out.println("Enter you choice to perform oprations ");
		int choice = sc.nextInt();	

		switch (choice) {
		case 1: {
               System.out.println("Add of num1 and num2 is="+(num1+num2));
               System.out.println("______________________________________________________");  
       		
               break;
		}
		case 2: {
			 System.out.println("Sub of num1 and num2 is="+(num1-num2));
			 System.out.println("______________________________________________________");  
				
			 break;
		}
		
		case 3: {
                temp="N";
                System.out.println();
                System.out.println("Thank you!!!");
                break;
		}
		default:
			System.out.println("Invalid input!!!");
		}
      }while(temp=="Y");  //N==Y false //Y===Y
	}

}
