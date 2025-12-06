package com.firstjava;

public class Second {

	int id;
	String name;
	static String cname="TCS";
	public Second(int id, String name) {
		
		this.id = id;
		this.name = name;
	}
	
	public void display() {
		System.out.println("id:"+id+" name:"+name+" companyname:"+cname);
	}
    
	public static void main(String[] args) {
		Second s=new Second(101,"Sanket");
		Second s1=new Second(102,"Pratik");
		s.display();
		s1.display();
	}
}
