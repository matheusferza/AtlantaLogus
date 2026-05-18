package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Status;
import br.com.frutarivideira.model.Usuario;

public class StatusDAO extends DAO{

	public Status salvar(Status status) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (status.getId() == 0) {
				em.persist(status);
			} else {
				status = em.merge(status);
			}
			em.getTransaction().commit();
			return status;
		} finally {
			em.close();
		}
	}

	public Status getById(int idStatus) throws SQLException {
		EntityManager em = getEntityManager();
		Status funcRetorno = null;
		try {
			funcRetorno = em.find(Status.class, idStatus);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Status getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		Status funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from Status as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (Status) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Status> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Status.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(Status status) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Status c = em.find(Status.class, status.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Status> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Status as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
