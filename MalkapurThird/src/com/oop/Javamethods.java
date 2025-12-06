package com.oop;

public class Javamethods {
    
	public void display() {
		System.out.println("its my first method");    //No parameter, no return

	}
	public void display2() {
		System.out.println("its my 2nd method");
	}
	
	//Parameter, no return
                     //10    20
	public void add(int a,int b) {
		int c=a+b; //10+20=30
		System.out.println("Add of two number is : "+c);
	}
	
	
	//Parameter and return

	public int sub(int a,int b,int c) {
		
		int d=a-b-c;
		
		return d;
		
	}
	
	public static void main(String[] args) {
		Javamethods j=new Javamethods();
		j.display();
		j.display2();
		j.add(10, 20);
		int s=j.sub(100, 50, 20);
		System.out.println("sun of 3 number is : "+s);

	}

}
