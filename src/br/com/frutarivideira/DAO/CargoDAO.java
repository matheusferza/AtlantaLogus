package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Cargo;
import br.com.frutarivideira.model.Usuario;

public class CargoDAO extends DAO {

	public Cargo salvar(Cargo cargo) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (cargo.getId() == 0) {
				em.persist(cargo);
			} else {
				cargo = em.merge(cargo);
			}
			em.getTransaction().commit();
			return cargo;
		} finally {
			em.close();
		}
	}

	public Cargo getById(int idCargo) throws SQLException {
		EntityManager em = getEntityManager();
		Cargo funcRetorno = null;
		try {
			funcRetorno = em.find(Cargo.class, idCargo);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Cargo getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		Cargo funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from Cargo as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (Cargo) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<Cargo> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Cargo.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(Cargo cargo) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Cargo c = em.find(Cargo.class, cargo.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Cargo> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Cargo as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
