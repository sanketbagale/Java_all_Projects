package com.arrays;

public class Stringrev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String a="hello";
String temp="";
for(int i=a.length()-1;i>=0;i--) {
	temp=temp+a.charAt(i);
	System.out.println(temp);
}

	}

}
