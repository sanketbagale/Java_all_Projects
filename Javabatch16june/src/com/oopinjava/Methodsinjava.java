package com.oopinjava;

public class Methodsinjava {
    
	
	public void display() {
		System.out.println("Its my first methos in java");
	}
	
	public void add(int a,int b) {
		int c=a+b;
		System.out.println("add="+c);
	}
	
	public int  sub(int a,int b) {
		int c=a-b;//20-10=10
		return c;	//10
	}
	
	
	
	public static void main(String[] args) {
	
      Methodsinjava mj=new Methodsinjava();
      mj.display();
      mj.add(10, 20);
      int sub=mj.sub(20, 10);
      System.out.println("sub="+sub);
      
		
	}

}
