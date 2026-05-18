package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.DescricaoCaixa;
import br.com.frutarivideira.model.Usuario;

public class DescricaoCaixaDAO extends DAO {

	public DescricaoCaixa salvar(DescricaoCaixa descricaoCaixa) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (descricaoCaixa.getId() == 0) {
				em.persist(descricaoCaixa);
			} else {
				descricaoCaixa = em.merge(descricaoCaixa);
			}
			em.getTransaction().commit();
			return descricaoCaixa;
		} finally {
			em.close();
		}
	}

	public DescricaoCaixa getById(int idDescricaoCaixa) throws SQLException {
		EntityManager em = getEntityManager();
		DescricaoCaixa funcRetorno = null;
		try {
			funcRetorno = em.find(DescricaoCaixa.class, idDescricaoCaixa);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public DescricaoCaixa getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		DescricaoCaixa funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from DescricaoCaixa as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (DescricaoCaixa) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<DescricaoCaixa> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(DescricaoCaixa.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(DescricaoCaixa descricaoCaixa) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			DescricaoCaixa c = em.find(DescricaoCaixa.class, descricaoCaixa.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<DescricaoCaixa> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from DescricaoCaixa as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
