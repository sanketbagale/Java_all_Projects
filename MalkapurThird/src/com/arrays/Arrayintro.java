package com.arrays;

import java.util.Scanner;

public class Arrayintro {

	public static void main(String[] args) {
		
		//Direct declaration 
		
		//int number[]= {10,20,30,40,50};
		
		//System.out.println(number[5]);
		
		//for(int i=0;i<number.length;i++) {
		//	System.out.println(number[i]);
    	//}
		
		
		
		//By using new Key word 
		
//		int arr[]=new int[5];
//		arr[0]=11;
//		arr[1]=22;
//		arr[2]=33;
//		arr[3]=44;
//		arr[4]=55;
	
		
	//	System.out.println(arr[2]);
		
//		for(int i=0;i<arr.length;i++) {
//		System.out.println("element at "+i+"th index is: "+arr[i]);
//		}
		
		
//		Scanner sc=new Scanner(System.in);
//		
//		int arr[]=new int[5];
//		
//		System.out.println("Enter an array elements:");
//		for(int i=0;i<arr.length;i++) {
//			System.out.println("Enter a element at "+i+"th index :");
//			arr[i]=sc.nextInt();
//			
//		}
//		System.out.println("___________________________________________________");
//		
//	   for(int i=0;i<arr.length;i++) {
//			System.out.println("element at "+i+"th index is: "+arr[i]);
//		}
		
		
		String name="Hello My Name is Sanket";
		String name2="sello";
		//String name1=name.toUpperCase();
//		System.out.println(name.trim());
//		System.out.println(name.replace("Sanket","Pratik"));
//		System.out.println(name.contains("Sanket"));
//		System.out.println(name.startsWith("H"));
//		System.out.println(name.indexOf('t'));
//		System.out.println(name.lastIndexOf('t'));
		
//		System.out.println(name2.equalsIgnoreCase(name));
	  
//		char ch[]=name.toCharArray();
//		for(char a:ch) {
//			System.out.println(a);
		
//	}
	   
		String[] namesplit=name.split(" ");
         
		for(String name3:namesplit) {
			System.out.println(name3);
		}
	}

}
