package com.strings;

import java.util.Scanner;

public class Checkalpha {

	public static void main(String[] args) {
		 char str[]= {'a','e','i','o','u'};
	   Scanner sc=new Scanner(System.in); 
	   System.out.println("Enter a char to check the number is vowel :");
	   char ch=sc.next().toLowerCase().charAt(0);
	   int flag=0;
	   
	   for(int i=0;i<str.length;i++) {
		   
		   if(str[i]==ch) {
			   flag=1;
			   break;
			   
		   }
		   
	   }
	   if(flag==1) {
		   System.out.println("given char is vowel");
	   }
	   else {
		   System.out.println("given char is  consonant");
	   }
		
	   
	   }

	}


