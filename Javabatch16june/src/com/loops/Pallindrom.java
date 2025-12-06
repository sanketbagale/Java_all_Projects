package com.loops;

import java.util.Scanner;

public class Pallindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int l=0;
		int temp=num;
		int sum=0;
		while(num!=0) {// 0!=0=f
			
			
			//    rev=(rev*10)+rem;
			   
			
			int rem=num%10;     //123  3--2--
			
			if(rem>l) {  //3>0---2>3 --1>3
				l=rem;  //l=3
			}
			num=num/10;  //12 --1---0
			
		}                   //12345
		System.out.println(l);
	}

}
