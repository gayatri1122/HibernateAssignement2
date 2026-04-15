package com.config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student;



public class HibernateConfig {
	
	public static void main(String[] args) {
		
		
		Configuration cfg = new Configuration();
		
		cfg.configure();
		
	    SessionFactory sf =	cfg.buildSessionFactory();
	    
	   Session ss= sf.openSession();
	   
	   Transaction tr = ss.beginTransaction();
	   
	   Student s1 = new Student();
	   
	   s1.setId(1);
	   s1.setName("hari");
	   s1.setMarks(67.90);
	   
	   
	   ss.save(s1);
	   
	  
	  
	  tr.commit();
	  
	  ss.close();
	   
	   
	}

}
