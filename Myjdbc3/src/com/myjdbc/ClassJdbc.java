package com.myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ClassJdbc {
	private static String url="jdbc:mysql://localhost:3306/myjdbc";
    private static String user="root";
    private static String pass="root";
    
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection(url,user,pass);
//			
//			if(con!=null) {
//				System.out.println("DAtabase Connected successfully!!! ");
//			}else {
//				System.out.println("Not COnnected!!!");
//				
//			}
			
			
//			String query="Select * from employ";
//			String query=String.format("Update employ set name='%s' where id=%o","Sanket",101);
//			String query="Delete from employ where id=150";
//		  	ResultSet res=stmt.executeQuery(query);
//			int rowAffected=stmt.executeUpdate(query);
//			while(res.next()) {
//				int id=res.getInt("id");
//				String name=res.getString("name");
//				System.out.println("ID="+id);
//				System.out.println("Name="+name);
//			}
			
		//	String query="Insert into employ(id,name) values(?,?)";
		//	String query="Delete From employ where id=?";
			String ch;
          do {
			
        	 // Statement stmt=con.createStatement();
			String query="Insert into employ(id,name) values(?,?)";
			PreparedStatement ptmt=con.prepareStatement(query);
			
			
			System.out.println("Enter ID=");
			int id=sc.nextInt();
			sc.nextLine();	
			System.out.println("Enter NAME=");
			String name=sc.nextLine();
			
			ptmt.setInt(1,id);
			
			ptmt.setString(2, name);
		
			
			int rowAffeted=ptmt.executeUpdate();
			if( rowAffeted>0) {
				System.out.println("Data Inserted Successfully!!");
			}else {
				System.out.println("Data Not Inserted Successfully!!");
			}
			
			
			System.out.println("You want to insert =(y/n)");
			 ch=sc.next();
			
			if(ch.equals("N")) {
			   ch="N";
				
			}
		}while(ch.toUpperCase().equals("Y"));
          
		System.out.println("Operation complete...");	
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
