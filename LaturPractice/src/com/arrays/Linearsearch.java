package com.arrays;

import java.util.Scanner;

public class Linearsearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]= {2,34,5,67,88,67};
		
		System.out.println("Enter the element to search:");
		int find=sc.nextInt();
		int i;
		int index=0;
		int fineme=0;
		for(i=0;i<arr.length;i++) {
			if(arr[i]==find) {
				fineme=arr[i];
				index=i;
			}
		}
        System.out.println("element find at  "+ index +"th index and element is:"+fineme );
	}

}
