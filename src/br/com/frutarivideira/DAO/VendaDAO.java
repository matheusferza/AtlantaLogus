package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Venda;

public class VendaDAO extends DAO {

	public Venda salvar(Venda venda) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (venda.getId() == 0) {
				em.persist(venda);
			} else {
				venda = em.merge(venda);
			}
			em.getTransaction().commit();
			return venda;
		} finally {
			em.close();
		}
	}

	public Venda getById(int idVenda) throws SQLException {
		EntityManager em = getEntityManager();
		return em.find(Venda.class, idVenda);
	}

	public void delete(Venda venda) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Venda c = em.find(Venda.class, venda.getId());
			em.remove(c);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<Venda> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Venda.class);
		criteria.add(Restrictions.like("dataVenda", "%" + nome + "%"));
		return criteria.list();
	}
	
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<Venda> listByCaixa(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Venda.class);
		criteria.add(Restrictions.like("dataVenda", "%" + nome + "%"));
		return criteria.list();
	}

	@SuppressWarnings("unchecked")
	public List<Venda> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Venda as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Venda> listarByDate(String data) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Date dataInicial = new SimpleDateFormat("dd/MM/yyyy").parse(data);
			Calendar fim = Calendar.getInstance();
			fim.setTime(dataInicial);
			fim.add(Calendar.DATE, 1);

			Query q = em.createQuery("select v from Venda v where v.dataVenda >= :inicio and v.dataVenda < :fim");
			q.setParameter("inicio", dataInicial);
			q.setParameter("fim", fim.getTime());
			return q.getResultList();
		} catch (ParseException e) {
			throw new SQLException("Data inválida. Use o formato dd/MM/yyyy.", e);
		} finally {
			em.close();
		}
	}
}
