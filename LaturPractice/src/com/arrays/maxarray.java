package com.arrays;

public class maxarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {27,64,23,67,18};
		int max=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
		
		}
		System.out.println("Max no. is: "+max);
		
		

	}

}
