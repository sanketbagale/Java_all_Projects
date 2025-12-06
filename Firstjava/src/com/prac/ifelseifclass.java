package com.prac;

import java.util.Scanner;

public class ifelseifclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// if- else if-else

		Scanner sc = new Scanner(System.in);
		// System.out.println("Enter Marks to check gread:");
//		int marks=sc.nextInt();

//		if(marks>=90) {
//			System.out.println("A Grade");
//		}else if(marks>=80) {
//			System.out.println("B Grade");	
//		}else if(marks>=70) {
//			System.out.println("c Grade");
//		}else if(marks>=60) {
//			System.out.println("d Grade");
//		}else {
//			System.out.println("fail");
//		}

		boolean condition = true;
		String SN = "";
		
		
		    do {
			System.out.println("First Enter Your value num1 and num2 ...");
			System.out.println("Enter num1:");
			int num1 = sc.nextInt();
			System.out.println("Enter num2:");
			int num2 = sc.nextInt();
			System.out.println();
			
			
			System.out.println(" 1 for add:");
			System.out.println(" 2 for sub:");
			System.out.println(" 3 for mul:");
			System.out.println(" 4 for div:");
			System.out.println(" 5 for mod:");
			System.out.println(" 6 for exit:");
			System.out.println(" 7 to perform again");
			System.out.println();

			System.out.println("Enter Your Choice to  perform operation.");
			int choice = sc.nextInt();//1

			switch (choice) {
			case 1: {

				System.out.println("Addition=" + (num1 + num2));
				break;
			}
			case 2: {

				System.out.println("Substraction=" + (num1 - num2));
				break;
			}
			case 3: {

				System.out.println("Multiplication=" + (num1 * num2));
				break;
			}
			case 4: {

				System.out.println("Division" + (num1 / num2));
				break;
			}
			case 5: {

				System.out.println("Modulas" + (num1 % num2));
				break;
			}
			
			
			default: {
				System.out.println("Invaliod Choice Chose between 1 to 5 only!!!");
			}
			
		  } 
			
			System.out.println("You want to  perform operation  (y/n)");
			SN=sc.next(); //y
			if(SN.equals("y")) {
				System.out.println("ok");
			}else {
				System.out.println("Thank You visit again");
			}
			
		}while(SN.equals("y"));
		

}

}
