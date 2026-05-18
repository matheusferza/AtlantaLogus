package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Usuario;

public class FuncionarioDAO extends DAO {

	public Funcionario salvar(Funcionario funcionario) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (funcionario.getId() == 0) {
				em.persist(funcionario);
			} else {
				funcionario = em.merge(funcionario);
			}
			em.getTransaction().commit();
			return funcionario;
		} finally {
			em.close();
		}
	}

	public Funcionario getById(int idFuncionario) throws SQLException {
		EntityManager em = getEntityManager();
		Funcionario funcRetorno = null;
		try {
			funcRetorno = em.find(Funcionario.class, idFuncionario);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Funcionario getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select f from Funcionario f where f.usuario.id = :idUsuario");
			q.setParameter("idUsuario", usuTemp.getId());
			return (Funcionario) q.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Funcionario> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Funcionario.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		// criteria.add(Restrictions.eq("nome", "Rafael"));
		// criteria.add(Restrictions.like("nome", "%R%"));
		// criteria.add(Restrictions.gt("ordem", 0));
		// gt() : maior que
		// ge() : maior ou igual que
		// lt() : menor que
		// le() : menor ou igual que
		// Criterion cr1 = Restrictions.like("nome", "%R%");
		// Criterion cr2 = Restrictions.like("nome", "%T%");

		// LogicalExpression exp = Restrictions.or(cr1, cr2);

		// criteria.add(exp);

		return criteria.list();
	}

	public void delete(Funcionario funcionario) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			Funcionario c = em.find(Funcionario.class, funcionario.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Funcionario> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Funcionario as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
