package com.control;

import java.util.Scanner;

public class Alpha {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter char to check:");
        char ch=sc.next().toLowerCase().charAt(0);
        
        if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u' ) {
        	System.out.println("Given char is vowel");
        }else {
        	System.out.println("Given char is consonant");
        }
        
	}

}
