package com.javaconstructors;

public class ConstructorsJava {
  
	int id;
	String name;
	
    public ConstructorsJava() {    //Default Constructor:-

		
	}	
    
    
    public ConstructorsJava(int id,String name) {  //) Parameterized Constructor:-
    	
    	this.id=id;
    	this.name=name;
    }
    
    public void display() {
    	System.out.println("name:"+name +" and id :"+id);
    }
     
    public static void main(String[] args) {
		 ConstructorsJava cj=new ConstructorsJava();
		 cj.display();
	}
   
}
