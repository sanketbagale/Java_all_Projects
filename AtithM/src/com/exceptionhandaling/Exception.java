package com.exceptionhandaling;

public class Exception {
        
          public static void main(String[] args) {
        	  int a=10;
        	  int b=0;
//        	 
        	try {
        		
        	  
        	  System.out.println(a/b);
        	 
        	 
       	     }
        	   catch (ArithmeticException e){
         	  	  e.printStackTrace();
         	  }
//         	  finally{
// 				System.out.println("Program ends...");
//         	  }
			
        	  
        	  System.out.println("value of a: "+a+"and b: "+b);
        	  
        	  if(a%2==0) {
        		  System.out.println("Given number is even. ");
        	  }else {
        		  System.out.println("Given number is odd. ");
        	  }
		}	

}
