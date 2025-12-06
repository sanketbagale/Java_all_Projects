package com.javastrings;

public class Stringseg {
    
	public int add(int a,int b) {
		int c=a+b;
		return b;
	}
	
	
	
	public static void main(String[] args) {
		
	
	
	//Using literal:-
	
//	String str1="hello";   //scp
	
	//Using New Key word:-
  
//	String str2=new String("hello");  //heap
//	
//	if(str1.equals(str2)) {   //scp==heap
//		System.out.println("same");   
//	}else {
//		System.out.println("Not same");
//	}
	
	                                       // 0  1  2   3  4  5 I
// 		String str1="hello";   //scp           h  e  l  l  o
//	    String str2=str1.concat("Sanket");//   1  2   3  4  5  L
//	
//		System.out.println(str2);
		
	//	length()
       
	//	System.out.println(str1.length());
	//	System.out.println(str1.charAt(4));
		
 		
 	//Rev string:-
 		
 		
// 		String rev="";
// 		for(int i=str1.length()-1;i>=0;i--) {
// 			rev=rev+str1.charAt(i);
// 		}
//		System.out.println("rev string is:    "+rev);
		
		
		//trim():-

	// 		String str1="   hello My name is   ";   //scp   
 		
 	//	System.out.println(str1.toUpperCase());
//	    System.out.println(str1.indexOf('h'));//3
//	     String str2=str1.trim();
//	    System.out.println(str2.indexOf('h'));
		
		
		//replace:-
//		String str1="hello";   //scp 
		
		//System.out.println(str1.replace("hello", "Hii"));
	    
		
		//contains:-
		
		//System.out.println(str1.contains("a"));
		
//		System.out.println(str1.startsWith("h")); //T
//		
//		System.out.println(str1.endsWith("o"));//T
//		
//		System.out.println(str1.indexOf('l'));//2
//		System.out.println(str1.lastIndexOf('l'));//3
		
		
//		String str1="hello";
//		String str2="sanket";
		
//		System.out.println(str1.equals(str2));
//		System.out.println(str1.equalsIgnoreCase(str2));// T
		
//		System.out.println(str2.compareTo(str1)); //h ---s  104-115=3-11
		
//		System.out.println();
		
		
		//String in java
		
//		String str1="Hello";    //L  (SCP)
//		
//		String str2=new String("Sanket"); //new (Heap)
//		
		
		//0  1 2 3 4 5
		// S a n k e t  L=6-1=5  
		
		//System.out.println(str1.charAt(0));
		
//		String str3=str1.concat(" my name is sanket");  //Hello my name is sanket ->false
//		
//		System.out.println(str3);//Hello my name is sanket ->true
		
		Stringseg obj1=new Stringseg();
		int result=obj1.add(10, 10);
		System.out.println("Addition of two number is: "+result);
				
		
	   
		
		
 }
	
}
