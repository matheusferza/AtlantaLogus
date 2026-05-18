package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.UnidadeMedida;
import br.com.frutarivideira.model.Usuario;

public class UnidadeMedidaDAO extends DAO{

	public UnidadeMedida salvar(UnidadeMedida unidadeMedida) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (unidadeMedida.getId() == 0) {
				em.persist(unidadeMedida);
			} else {
				unidadeMedida = em.merge(unidadeMedida);
			}
			em.getTransaction().commit();
			return unidadeMedida;
		} finally {
			em.close();
		}
	}

	public UnidadeMedida getById(int idUnidadeMedida) throws SQLException {
		EntityManager em = getEntityManager();
		UnidadeMedida funcRetorno = null;
		try {
			funcRetorno = em.find(UnidadeMedida.class, idUnidadeMedida);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public UnidadeMedida getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		UnidadeMedida funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from UnidadeMedida as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (UnidadeMedida) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<UnidadeMedida> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(UnidadeMedida.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(UnidadeMedida unidadeMedida) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			UnidadeMedida c = em.find(UnidadeMedida.class, unidadeMedida.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<UnidadeMedida> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from UnidadeMedida as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
