package com.oops;

public class Demo1 extends Demo {
	
	int b;
//     @Override
//    public void dispay() {
//    	
//    	super.dispay();
//    	System.out.println("I modify demo(parent) class in demo1(chield) class");
//    }
    public  Demo1(int b,int a,String str) {
    	super(a, str);
    	 this.b=b;
     } 
    
    public void show() {
    	System.out.println(b+ " " +a+" "+str);
    }
    
    public void parentmethod() {
    	super.dispay();
    	System.out.println("I am in demo class modify the demo1 class");
    }
}
