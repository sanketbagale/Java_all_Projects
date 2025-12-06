package com.loops;

public class Whileloop {

	public static void main(String[] args) {
//		int i=11;
		
//		while(i<=10) {
//			System.out.println("In the while loop:"+i);
//			i++;
//		}
		
//		for(int i =1; i<=10;i++) {
//			while(i % 2 == 0) {
//				System.out.println(i);
//				break;
//			}
//		}
		
		int num=1235; 
		int count=0;
		while(num!=0) {
			
			int rem=num%10;
			count=count+1;
			num=num/10;
			
			
			
		}
		System.out.println(count);
		
		

	}

}
