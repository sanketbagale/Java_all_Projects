package com.javaconstructors;

public class Addnumber {
   int a;//100
   int b;//200
   
   
   public Addnumber() {     //Non para
	// TODO Auto-generated constructor stub
   }
   
   public Addnumber(int a,int b) {   //para
	   this.a=a;
	   this.b=b;
	   
   }
   
   int add() {
	   //System.out.println("add of a and b is="+ (a+b));
	   int c=a+b;
	   return c;//300
   }
   
   
   
}
