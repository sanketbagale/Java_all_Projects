package com.hibernate.Hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.Hibernatedemo.entity.Userinfo;
import com.hibernate.Hibernatedemo.util.HibernateUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hibernate Demo Project " );
        
        Userinfo userinfo=new Userinfo();
        userinfo.setUsername("Pratik");
        userinfo.setUsercity("Hydrabad");
        
        SessionFactory sessionFactory=HibernateUtil.getseSessionFactory();
        
        Session session=sessionFactory.openSession();
        
        Transaction transaction=null;
        
        try {
			
        	 transaction=session.beginTransaction();
        	 
        	 session.persist(userinfo);
        	
        	 System.out.println("Data added successfully ");
		} catch (Exception e) {
			e.printStackTrace();
		}
        
        finally {
			session.close();
		}
        		
    }
}
