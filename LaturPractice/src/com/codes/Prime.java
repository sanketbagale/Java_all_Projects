package com.codes;

public class Prime {

	public static void main(String[] args) {
		int num=10;
		int flag=0;
		for(int i=2;i<num;i++) {
			
			if(num%i==0) {
				flag=1;
				break;
			}
		}
		
		if(flag==1) {
			System.out.println("Not Prime");
		}
		else {
			System.out.println("Prime");
		}
	}

}
