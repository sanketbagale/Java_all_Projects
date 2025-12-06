package com.oops;

public class Default {
 
	int id;
	String name;
	
	
	public Default() {
		//System.out.println("In default constructor...");   //default
	}
	
	public Default(int id,String name) {
		this.id=id;
		this.name=name;                //parameterized constructor
		
	}
	
	public void display() {
		System.out.println("id:"+ id+"  name:" + name);
	}
	
	
    public static void main(String[] args) {
		Default d=new Default(101,"Sanket");
		d.display();
    }
    
}








