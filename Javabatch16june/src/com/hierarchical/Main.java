package com.hierarchical;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		ClassB b=new ClassB() ;
		b.displayA();
		b.displayB();
		System.out.println("------------------------");
		ClassD d=new ClassD();
		d.displayA();
		d.displayD();
		System.out.println("-------------------------");
		
		ClassC c=new ClassC();
		c.displayA();
		
		d.displayA();
		b.displayA();
	}

}
