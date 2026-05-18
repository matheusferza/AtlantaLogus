package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Caixa;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Venda;

public class CaixaDAO extends DAO {

	public Caixa salvar(Caixa caixa) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (caixa.getId() == 0) {
				em.persist(caixa);
			} else {
				caixa = em.merge(caixa);
			}
			em.getTransaction().commit();
			return caixa;
		} finally {
			em.close();
		}
	}

	public Caixa getById(int idCaixa) throws SQLException {
		EntityManager em = getEntityManager();
		Caixa funcRetorno = null;
		try {
			funcRetorno = em.find(Caixa.class, idCaixa);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Caixa getCaixaByStatus(Funcionario funcionario) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select c from Caixa c where c.funcionario.id = :idFuncionario and c.status.id = 1");
			q.setParameter("idFuncionario", funcionario.getId());
			return (Caixa) q.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} finally {
			em.close();
		}
	}
	
	public Caixa getCaixaByFuncionario(Funcionario funcionario) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select c from Caixa c where c.funcionario.id = :idFuncionario order by c.id desc");
			q.setParameter("idFuncionario", funcionario.getId());
			q.setMaxResults(1);
			return (Caixa) q.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Caixa> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Caixa.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(Caixa caixa) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			Caixa c = em.find(Caixa.class, caixa.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Caixa> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Caixa as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}

	@SuppressWarnings("unchecked")
	public List<Venda> getByStatus(int id) {
		EntityManager em = getEntityManager();
		try {
			Query q1 = em.createQuery("select v from Venda v where v.caixa.id = :idCaixa");
			q1.setParameter("idCaixa", id);
			List<Venda> listaCaixaRetorno = q1.getResultList();
			return listaCaixaRetorno;
		} finally {
			em.close();
		}
	}
}
