package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.model.Usuario;

public class ProdutoDAO extends DAO {

	public Produto salvar(Produto produto) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (produto.getId() == 0) {
				em.persist(produto);
			} else {
				produto = em.merge(produto);
			}
			em.getTransaction().commit();
			return produto;

		} finally {
			em.close();
		}
	}

	public Produto getById(int idProduto) throws SQLException {
		EntityManager em = getEntityManager();
		Produto funcRetorno = null;
		try {
			funcRetorno = em.find(Produto.class, idProduto);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public Produto getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		Produto funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from Produto as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (Produto) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Produto> listByName(String descricao) throws SQLException {
		Criteria criteria = getSession().createCriteria(Produto.class);
		criteria.add(Restrictions.like("descricao", "%" + descricao + "%"));

		return criteria.list();
	}

	public void delete(Produto produto) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Produto c = em.find(Produto.class, produto.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	@SuppressWarnings("unchecked")
	public List<Produto> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Produto as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}