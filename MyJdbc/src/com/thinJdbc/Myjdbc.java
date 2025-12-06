package com.thinJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;



public class Myjdbc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/myjdbc";
		String username="root";
		String pass="root";
		try {
              Class.forName("com.mysql.cj.jdbc.Driver");
              
              Connection con=DriverManager.getConnection(url,username,pass);
              
              if(con!=null) {
            	  System.out.println("Databse Connected Successfully");
            	  System.out.println("_________________________________________________________");
              }else {
            	  System.out.println("Databse Not Connected");
              }
              
              Statement stm=con.createStatement();
              
              String query="select * from emp";
              //String query=String.format("Insert into emp(id,name,salary) values(%o,'%s',%o)",103,"Omkar",60000);
              
             // int rowAffected=stm.executeUpdate(query);
              ResultSet sr=stm.executeQuery(query);
//              if(rowAffected>0) {
//            	  System.out.println("Data inserted successfully");
//              }else {
//            	  System.out.println("Data not inserted");
//              }
              
              while(sr.next()) {
            	  int id=sr.getInt("id");
            	  String name=sr.getString("name");
            	  int salary=sr.getInt("Salary");
            	  System.out.println("id = "+id);
            	  System.out.println("Name = "+name);
            	  System.out.println("Salary = "+salary);
            	  System.out.println("____________________");
              }
              
		}catch(Exception e ){
			e.printStackTrace();
			
		}
		}

}
