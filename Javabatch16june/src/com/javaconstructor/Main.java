package com.javaconstructor;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
//		Myconstructor mc=new Myconstructor(101,"pratik",50000);
//		mc.display();
    
		
		//Add obj
		
//		Add a=new Add(100,100);
//		System.out.println("Add of two number is="+a.addoperation());
		
		//Revsring obj
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.println("Enter a string :");
//		String name=sc.next();
//		
//		Revstring revstring=new Revstring(name);
//		System.out.println("rev string is="+revstring.revMethod());
		
		Myconstructor mc=new Myconstructor(101,"pratik",50000);
		
		Myconstructor mc2=new Myconstructor(mc);
		
		System.out.println("Original"+mc.id+" "+mc.name);
		System.out.println("Copy"+mc2.id+" "+mc2.name);
	}

}
