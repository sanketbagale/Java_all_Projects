package com.control;

import java.util.Scanner;

public class Ifelseif {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Marks:");
		int marks=sc.nextInt();
		if(marks>=90) {
			System.out.println("A gread");
		}
		else if(marks>=80){
			System.out.println("B gread");
		}
		else if(marks>=60) {
			System.out.println("C+ gread");
		}
		else if(marks>=45) {
			System.out.println("C gread");
		}
		else {
			System.out.println("fail");
		}
		
	}

}
