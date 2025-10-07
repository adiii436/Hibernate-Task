package com.main;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Gangster;
import com.entity.Police;

public class Main {
	
	public static void main(String[] args){
		
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Gangster.class);
		cfg.addAnnotatedClass(Police.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Gangster e3 = new Gangster();
		
		e3.setGang_id(3);
		e3.setName("Aditya");
		
		Gangster e4 = new Gangster();
		
		e4.setGang_id(4);
		e4.setName("Dhiraj");
		
		Police p3 = new Police();
		p3.setP_id(3);
		p3.setPoliceName("Omkar");
		
		Police p4 = new Police();
		p4.setP_id(4);
		p4.setPoliceName("Rohit");
		
		ArrayList<Gangster> gangList = new ArrayList<>();
		ArrayList<Police> pList = new ArrayList<>();
		
		gangList.add(e3);
		gangList.add(e4);
		
		
		pList.add(p3);
		pList.add(p4);
		
		e3.setPolice(pList);
		e4.setPolice(pList);
		
		// optional because i am using cascade all 
//		p1.setEmployees(empList);
//		p2.setEmployees(empList);
		
		ss.persist(e3);
		ss.persist(e4);
		
	 // will save automatic beacuse of cascase
//		ss.persist(p1);       
//		ss.persist(p2);
		
		tr.commit();
		ss.close();
		

		
		
	}

}