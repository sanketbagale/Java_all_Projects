package com.javafirst;

import java.util.Scanner;

public class Javafirst {

	public static void main(String[] args) {

		int arr[]=new int[100];
		int ans=0;
		int Addflag=0;
		int Subflag=0;
		int done=0;
		Scanner sc=new Scanner(System.in);
//		for(int i=0;i<=99;i++) {
//			arr[i]=i;
//		}
		int length=10;

		double random=Math.random();

		int valu=(int) (length*random);
		System.out.println(valu);
		while(done==0) {
			while(Addflag==0) {
				System.out.println("Addition task ");
				System.out.println("Enter value of 1st num:");
				int num1=sc.nextInt();
				System.out.println(" Enter value of 2nd num:");
				int num2=sc.nextInt();

				ans=num1+num2;
				if(ans==valu) {
					System.out.println("Pass");
					Addflag=1;

				}
				else
				{
					System.out.println("Try again");
				}
			}
			while(Subflag==0) {
				System.out.println("Sub task ");
				System.out.println("Enter value of 1st num:");
				int num1=sc.nextInt();
				System.out.println(" Enter value of 2nd num:");
				int num2=sc.nextInt();

				ans=num1-num2;
				if(ans==valu) {
					System.out.println("Pass");
					Subflag=1;

				}
				else
				{
					System.out.println("Try again");
				}
			}
			done=1;
		}	
		System.out.println("Good job");
	}

}
