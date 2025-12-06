package com.hibernate.Myhibernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.Myhibernate.entity.Student;
import com.hibernate.Myhibernate.util.HibernateUtil;





/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        Student std=new Student();
        std.setName("sanket");
        std.setBranch("ENTC");
        
        SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
        
        Session session=sessionFactory.openSession();
        
        Transaction transaction =null;
        
        try {
			transaction=session.beginTransaction();
			
			session.persist(std);
			
			System.out.println("Data save successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
        finally {
			session.close();
		}
    }
}
