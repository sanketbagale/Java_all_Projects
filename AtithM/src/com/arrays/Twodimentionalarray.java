package com.arrays;

public class Twodimentionalarray {

	public static void main(String[] args) {
	
	 int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
	 int fetch=0;
	 for(int i=0;i<arr.length;i++) //row
	 { 
		 for(int j=0;j<arr[i].length;j++) {
			 System.out.println(arr[i][j]);
			 //fetch=arr[0][0];
		 }
		 //System.out.println();
	 }
	 //System.out.println(fetch);

	}

}
