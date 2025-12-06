package com.firstprogram;

public class revstring {
	 public static void main(String[] args) {
		String myname="Sanket";
		int i;
		String temp="";
		for( i=myname.length()-1;i>=0;i--)
		{  
			temp=temp+myname.charAt(i);

		}
         System.out.println(temp);
	 }

}