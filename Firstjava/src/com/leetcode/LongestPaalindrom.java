package com.leetcode;

public class LongestPaalindrom {

	
	public String pallindrom(String s) {
		
		
		int med; 
	      int len=s.length();
	      int count=0;
	      int max=0;
	      int rightcond=len-1;
	      String result="";
	      if(s==null || s.length()<=0) return "";


	    
	      
	         med=len/2;   //5/2=2
	         
	         int Right=med+1;
	         int Left=med-1;
	         char Rch=s.charAt(Right);
	         char Lch=s.charAt(Left);
	         while(Left>=0 && Right<=rightcond){
	           if(Rch==Lch){
	             max=Right-Left+1;
	             Right++;
	             Left++;
	             
	             result= s.substring(Left,Right+1);  

	             }

	         }  
		
		return result;

	}
	
	
	public static void main(String[] args) {
		LongestPaalindrom lp=new LongestPaalindrom();
		lp.pallindrom("aaaa");
	}
}


