package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.FormaPagamento;
import br.com.frutarivideira.model.Usuario;

public class FormaPagamentoDAO extends DAO {

	public FormaPagamento salvar(FormaPagamento formaPagamento) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (formaPagamento.getId() == 0) {
				em.persist(formaPagamento);
			} else {
				formaPagamento = em.merge(formaPagamento);
			}
			em.getTransaction().commit();
			return formaPagamento;
		} finally {
			em.close();
		}
	}

	public FormaPagamento getById(int idFormaPagamento) throws SQLException {
		EntityManager em = getEntityManager();
		FormaPagamento funcRetorno = null;
		try {
			funcRetorno = em.find(FormaPagamento.class, idFormaPagamento);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public FormaPagamento getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		FormaPagamento funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from FormaPagamento as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (FormaPagamento) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<FormaPagamento> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(FormaPagamento.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(FormaPagamento formaPagamento) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			FormaPagamento c = em.find(FormaPagamento.class, formaPagamento.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<FormaPagamento> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from FormaPagamento as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
