package com.javaarrays;

import java.util.Scanner;

public class Java_Arrays {

	public static void main(String[] args) {
		
//		int arr[]= {10,20,30,40,50};
//		String str[]= {"om","Pratik","Samarth","Atharva"};
//		
//		System.out.println("Element at 0th index is="+arr[0]);
//		System.out.println("Element at 0th index is="+arr[4]);
//		System.out.println("Element at 0th index is="+str[0]);
		
		
		//array using new keyword.
//	   int num[]=new int[5];
//	   num[0]=101;
//	   num[1]=102;
//	   num[2]=103;
//	   num[3]=104;
//	   num[4]=105;
//	   
//	   for(int i=0;i<num.length;i++) {
//		   System.out.println("Element at"+i+"th index is="+num[i]);
//	   }
		
		Scanner sc=new Scanner(System.in);
		
//		int val[]=new int[6];
//		
//		for(int i=0;i<val.length;i++) {
//			System.out.println("Enter element at "+i+"th index:");
//			val[i]=sc.nextInt();
//		
//		}
		
		int arr1[]= {1,2,3};
		int arr2[]= {4,5,6};
		
				

		for(int i = 0; i < arr1.length; i++){
		    arr2[i] = arr1[i];
		}
		for(int i=0;i<arr1.length;i++)
				{
			      System.out.println(arr1[i]);
				}		
		
		
	}		
}
