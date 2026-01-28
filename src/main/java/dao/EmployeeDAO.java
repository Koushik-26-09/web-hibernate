package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entities.EmployeeEntity;

public class EmployeeDAO {
	Session session=null;
	public EmployeeDAO() throws Exception{
		super();
		this.session=HibernateSession.getSession();
	}
	
	
	public void addEmployee(EmployeeEntity emp) throws Exception{
		Transaction transaction=session.beginTransaction();
		session.persist(emp);
		transaction.commit();
	}
	
	public List<EmployeeEntity> findAllEmployees() throws Exception{
		Transaction transaction=session.beginTransaction();
		List<EmployeeEntity> list= session.createNamedQuery("EmployeeEntity.findAllWithQualOuter").list();
		transaction.commit();
		return list;
	}
}
