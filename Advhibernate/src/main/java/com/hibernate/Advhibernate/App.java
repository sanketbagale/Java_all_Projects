package com.hibernate.Advhibernate;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.Advhibernate.entity.Employee;
import com.hibernate.Advhibernate.util.HibernateUtil;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hibernate project " );
        
        
        Employee employee=new Employee();
        
        employee.setEmpname("Omkar");
        employee.setSalary(50000);
        
        SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
        
        Session session=sessionFactory.openSession();
        
        Transaction transaction=null;
        try {
        	transaction=session.beginTransaction();
        	
        	session.persist(employee);
        	
        	System.out.println("Data save successfully");
        }catch (Exception e) {
			e.printStackTrace();
		}
    }
}
