package com.oop;

public class RevString {
                          //Hello  
	public String revStr(String str1) {
		
		String rev=" ";
		
		for(int i=str1.length()-1;i>=0;i--) {
			
			rev=rev+str1.charAt(i);
		}
		return rev;
		
	}
	
	public static void main(String[] args) {
	   
		RevString r=new RevString();
		String mainrev=r.revStr("Hello");
        System.out.println("REv string is:"+mainrev);
	}

}
