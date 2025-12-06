package com.inheritance;

public class classB extends classA{
	
	int salary;
	
	
	public classB(int id,String name,int salary) {
		super(id,name);
		this.salary=salary;
	}
   public void displayB() {
	   System.out.println("I am in B class");
   }
   
   public void showInt() {
	   System.out.println(  id +name+salary);
   }
}
