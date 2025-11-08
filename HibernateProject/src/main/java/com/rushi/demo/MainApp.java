package com.rushi.demo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

	public static void main(String[] args) {
		Students std=new Students("rushi","SYCET","Sambhajinagar");
		Configuration cfg = new Configuration();
		cfg.configure("configuration.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session ses=factory.openSession();
		Transaction tr=ses.beginTransaction();
        ses.persist(std);
    
        tr.commit();
        ses.close();
	}

}
