	package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;




public class Myjdbcex {
    
	private static String url="jdbc:mysql://localhost:3306/myjdbc";
	private static String user="root";
	private static String pass="root";
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {

			Connection con = DriverManager.getConnection(url, user, pass);
            
			
			if (con != null) {
				System.out.println("Connected Successfully");
			} else {
				System.out.println("Not Connected");
			}
			
			
//			Statement stmt=con.createStatement();
			
//select			
//		    String query="SELECT * FROM employ"; //Shoe DATA from database
//Insert
//			String query=String.format("INSERT INTO employ(id,name) VALUES(%o,'%s')",104,"Atharva" ); //INsert data to database		                                       
//			ResultSet res=stmt.executeQuery(query);
			
//Update			
//	        String query=String.format("Update employ set name='%s' where id=%o","OM",102);
//	        String query=String.format("Update employ set id=%o where id=%o", 103,105);		
			
//Delete	
//			String query=String.format("Delete from employ where id=%o",102);		
//			int rowAffected=stmt.executeUpdate(query);
			
//			while(res.next()) {
//				int id=res.getInt("id");
//				String name=res.getString("name");
//				
//				System.out.println("ID="+id);
//				System.out.println("NAME="+name);
//			}
			
//			if(rowAffected>0) {
//				System.out.println("Data Deleted Successfully!!!");
//			}else {
//				System.out.println("Data Not Deleted!!!");
//			}
	//Inser using preparedstmt
			
//			String query="Insert into employ(id,name) values(?,?)";
	//Get using preparedstmt		
//			String query="Select * from employ";
		
	//Update  using preparedstmt	
	    Scanner sc=new Scanner(System.in);	
		boolean stop=false;
		
		
		while(stop==false){	
			
			
		String query="insert into employ(id,name) values(?,?)";	
		PreparedStatement ptmt=con.prepareStatement(query);
		System.out.println("Enter id:");
		int subid=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name:");
		String subname=sc.nextLine();
		
		
			
			ptmt.setInt(1,subid);
			ptmt.setString(2,subname);
			
//			ResultSet res=ptmt.executeQuery();
//			while(res.next()) {
//				System.out.println("ID="+res.getInt("id"));
//				System.out.println("NAME="+res.getString("name"));
//				System.out.println("-------------------------------");
//			}
			ptmt.addBatch();
			
			int[] rows=ptmt.executeBatch();
			for(int i=0;i<rows.length;i++) {
				if(rows[i]==0) {
					System.out.println("Data not inserted at "+rows[i]);
				}else {
					System.out.println("Data Updated Successfully!!!");
				}
			}
//			
			
			System.out.println("You want to insert more data(y/n)");
			String choice=sc.nextLine();
			if(choice.toUpperCase().equals("N")) {
				stop=true;
				System.out.println("Operation complete \n Thank You");
			}
			
		  }	 
		} catch (Exception e) {
			e.printStackTrace();
		}

	}}
