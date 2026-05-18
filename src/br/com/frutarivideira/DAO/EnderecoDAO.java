package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Endereco;
import br.com.frutarivideira.model.Usuario;

public class EnderecoDAO extends DAO {

	public Endereco salvar(Endereco endereco) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (endereco.getId() == 0) {
				em.persist(endereco);
			} else {
				endereco = em.merge(endereco);
			}
			em.getTransaction().commit();
			return endereco;
		} finally {
			em.close();
		}
	}

	public Endereco getById(int idEndereco) throws SQLException {
		EntityManager em = getEntityManager();
		Endereco funcRetorno = null;
		try {
			funcRetorno = em.find(Endereco.class, idEndereco);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Endereco getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		Endereco funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from Endereco as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (Endereco) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Endereco> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Endereco.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(Endereco endereco) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Endereco c = em.find(Endereco.class, endereco.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Endereco> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Endereco as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}