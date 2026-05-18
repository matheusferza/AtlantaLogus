package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Sexo;
import br.com.frutarivideira.model.Usuario;

public class SexoDAO extends DAO {

	public Sexo salvar(Sexo sexo) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (sexo.getId() == 0) {
				em.persist(sexo);
			} else {
				sexo = em.merge(sexo);
			}
			em.getTransaction().commit();
			return sexo;
		} finally {
			em.close();
		}
	}

	public Sexo getById(int idSexo) throws SQLException {
		EntityManager em = getEntityManager();
		Sexo funcRetorno = null;
		try {
			funcRetorno = em.find(Sexo.class, idSexo);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Sexo getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		Sexo funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from Sexo as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (Sexo) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Sexo> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Sexo.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(Sexo sexo) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			Sexo c = em.find(Sexo.class, sexo.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Sexo> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Sexo as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
