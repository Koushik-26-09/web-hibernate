package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateSession {
 public static Session session=null;
 
 public static Session getSession() throws Exception {
	 
	if(session==null) {
		Configuration conf=new Configuration();
		conf.configure("hibernate.cfg.xml");
		SessionFactory factory = conf.buildSessionFactory();
        session = factory.openSession();
	}
	return session;
	 
 }
}
