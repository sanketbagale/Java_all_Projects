package com.interviewque;

public class Facnumber {

	public static void main(String[] args) {

		
		//	fact number  5=5*4*3*2*1
		
//		int num=5;
//		int fact=1;
//		for(int i=1;i<=num;i++) {
//			fact=fact*i;
//		}
//		System.out.println("Fact of "+num+" is ="+fact);
		
		//prime number:-
		
//		int num=3;
//		int flag=0;
//		for(int i=2;i<num;i++) {
//			
//			if(num%i==0) {
//				flag=1;
//				break;
//			}
//			
//		}
//		if(flag==1) {
//			System.out.println("Number is not prime");
//		}else {
//			System.out.println("Number is prime");
//		}
		
		//Swapping of two number using 3rd variable
		
//		int a=100;
//		int b=50;
//		System.out.println("before swapping a="+a +" & b="+b);
//		int temp=a;  //temp=100
//		a=b;          //a=50
//		b=temp;      //b=100
//		
//		System.out.println("after swapping a="+a +" & b="+b);
		
		//Swapping of two number not  using 3rd variable
		
//		int a=100;
//		int b=50;
//		System.out.println("before swapping a="+a +" & b="+b);
//		a=a+b;  //a=100+50=150  //a=11+17=28
//		b=a-b;  //b=150-50=100  //b=28-17=11
//		a=a-b;  //a=150-100=50  //a=28-11=17
//		System.out.println("after swapping a="+a +" & b="+b);
		
		
		//reverse number 
		
//		int num=123;
//		int rev=0;
//		while(num!=0) {
//			int rem=num%10;
//			    rev=(rev*10)+rem;
//			    num=num/10;
//		}
//		System.out.println("REv number is ="+rev);
		
		
		//pallindrom-->  eg-101 -->rev 101 / 121 / 12321 /191 /111
//		int num=12321;
//		int rev=0;
//		int temp=num;
//		while(num!=0) {
//			int rem=num%10;
//			    rev=(rev*10)+rem;
//			    num=num/10;
//		}
//		  //321==123 
//		if(rev==temp) {
//			System.out.println("Numebr is pallindrom");
//		}else {
//			System.out.println("Numebr is not pallindrom");
//		}
		
		
		//rev string  eg-=hello -->olleh
		
//		String str="hello";
//		String rev_str="";
//		for(int i=str.length()-1;i>=0;i--) {
//			
//			rev_str=rev_str+str.charAt(i);//o+""=o//o=o+l=ol//ol=ol+l=oll//oll=oll+olle//olle+h=olleh
//		}
//		
//		System.out.println("REv string is: "+rev_str);
//		
		
		//palindrom string eg-nayan,madam
		
//		String str="madam";//fo==of
//		String rev_str="";
//		for(int i=str.length()-1;i>=0;i--) {
//			
//			rev_str=rev_str+str.charAt(i);
//		}
//		if(str.equals(rev_str)) {
//			System.out.println("String is pallindrom");
//			
//		}else {
//			System.out.println("Not pallindrom");
//		}
		
			
	}

}
