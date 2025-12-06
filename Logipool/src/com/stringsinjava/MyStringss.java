package com.stringsinjava;

public class MyStringss {

	public static void main(String[] args) {
		String s1="sanket";
		String s2="sBnket";
		String s3="Bagale";
		String s4="my name is sanket";
		//System.out.println(s1.length());
		//System.out.println(s1.charAt(3));
        //System.out.println(s1.equals(s2));
		//System.out.println(s1.equalsIgnoreCase(s3));
		//System.out.println(s1.compareTo(s2));
		//System.out.println(s1.substring(0,3));
		//System.out.println(s1.toUpperCase());
		//System.out.println(s4);
		//System.out.println(s4.trim());
		//System.out.println(s1.replace("s", "a"));
	//	String[] s5=s4.split(" ");
//		
//		for(String s6:s5) {
//			System.out.println(s6);
//		}
//		
//	for(int i=0;i<s5.length;i++) {
//			System.out.println(s5[0]);
//		}
//		//System.out.println(s5.ch);
		
		String s11="aabbcciioo";
		int v=0;
		int c=0;
//		for(int i=0;i<s11.length();i++) {
//			
//			char ch=s11.charAt(i);
//			
//			if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u' ) {
//				v+=1;
//			}
//			else {
//				c+=1;
//			}
//			
//		}
//		System.out.println("vowels count is= "+v);
//		System.out.println("consonant count is="+c);
		
		//count the number of words in a stirng
		
		String[] split=s4.split(" ");
		String rev="";
		String temp="";
		for(int i=0;i<split.length;i++) {
				temp=split[i];	
				for(int j=temp.length();j>=0;j++) {
					rev=rev+temp.charAt(i);
				}
		}
		System.out.println("Count of words in a given string is ="+rev );
	}
	
	

}
