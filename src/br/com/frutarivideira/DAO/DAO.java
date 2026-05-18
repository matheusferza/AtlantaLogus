package br.com.frutarivideira.DAO;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.hibernate.Session;
//import org.hibernate.ejb.EntityManagerImpl;

public class DAO {

	private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("frutaria_videira_db");


	public EntityManager getEntityManager(){
		return EMF.createEntityManager();
	}
	
	public DAO() {
	}
	
	public Session getSession(){
	    Session session = (Session) getEntityManager().getDelegate();
	    return session;
	}
}
