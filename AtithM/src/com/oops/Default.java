package com.oops;

public class Default {
  
  int id;
  String name;
  int salary;
  
  
  public Default(int id,String name,int salary) {
	  this.id=id;
	  this.name=name;
	  this.salary=salary;
  }
  
  public void display() {
	  System.out.println("id:  "+id+"  name:"+name+"  salary:"+salary);
  }
  
  public void salaryCheck() {
	  if(salary>=50000) {
		  System.out.println("Greater salary");
	  }
	  else
	  {
		  System.out.println("less salary");
	  }
  }
	 
  public static void main(String[] args) {
	
	  Default d=new Default(101,"sanket",50000);
	  //d.display();
	  d.salaryCheck();
}	
}
