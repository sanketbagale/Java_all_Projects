package com.hibernate.Myhibernate.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;





public class HibernateUtil {
  
	private static SessionFactory sessionFactory;
	static {
		try {
			Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml"); // load config file
            sessionFactory = cfg.buildSessionFactory();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
