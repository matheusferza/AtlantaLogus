package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Usuario;

public class ItemVendaDAO extends DAO {

	public ItemVenda salvar(ItemVenda itemVenda) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (itemVenda.getId() == 0) {
				em.persist(itemVenda);
			} else {
				itemVenda = em.merge(itemVenda);
			}
			em.getTransaction().commit();
			return itemVenda;
		} finally {
			em.close();
		}
	}

	public ItemVenda getById(int idItemVenda) throws SQLException {
		EntityManager em = getEntityManager();
		ItemVenda funcRetorno = null;
		try {
			funcRetorno = em.find(ItemVenda.class, idItemVenda);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	public ItemVenda getByUsuario(Usuario usuTemp) throws SQLException {
		EntityManager em = getEntityManager();
		ItemVenda funcRetorno = null;
		try {
			Query q = em.createQuery("select object(f) from ItemVenda as f where id_usuario = '" + usuTemp.getId() + "'");
			funcRetorno = (ItemVenda) q.getSingleResult();
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<ItemVenda> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(ItemVenda.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));
		
		return criteria.list();
	}

	public void delete(ItemVenda itemVenda) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			ItemVenda c = em.find(ItemVenda.class, itemVenda.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<ItemVenda> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from ItemVenda as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
	
//	public List<ItemVenda> listarByIdVenda() throws SQLException {
//		EntityManager em = getEntityManager();
//		try {
//			Query q = em.createQuery("select object(v) from ItemVenda v where DATE(datavenda) = DATE('"+data+"')");
//			return q.getResultList();
//		} finally {
//			em.close();
//		}
//	}
}
