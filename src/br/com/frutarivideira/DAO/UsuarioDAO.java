package br.com.frutarivideira.DAO;

import java.sql.SQLException;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import br.com.frutarivideira.model.Usuario;

public class UsuarioDAO extends DAO {

	public Usuario salvar(Usuario usuario) throws SQLException {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			if (usuario.getId() == 0) {
				em.persist(usuario);
			} else {
				usuario = em.merge(usuario);
			}
			em.getTransaction().commit();
			return usuario;
		} finally {
			em.close();
		}
	}

	public Usuario getById(int idUsuario) throws SQLException {
		EntityManager em = getEntityManager();
		Usuario funcRetorno = null;
		try {
			funcRetorno = em.find(Usuario.class, idUsuario);
			return funcRetorno;
		} finally {
			em.close();
		}
	}

	// Em br.com.frutarivideira.DAO.UsuarioDAO
public Usuario getByName(String nomeUsuario) throws SQLException {
    EntityManager em = getEntityManager();
    try {
        // Use HQL/JPQL com parâmetros nomeados para segurança e clareza
        TypedQuery<Usuario> q = em.createQuery("SELECT u FROM Usuario u WHERE u.usuario = :nome", Usuario.class);
        q.setParameter("nome", nomeUsuario);
        
        // Use getResultList() e verifique se a lista está vazia
        List<Usuario> usuarios = q.getResultList();
        
        if (usuarios.isEmpty()) {
            return null; // Retorna null se nenhum usuário for encontrado
        } else if (usuarios.size() > 1) {
            // Isso indica um problema de dados (multiplos usuários com o mesmo nome)
            // Você pode logar um erro ou lançar uma exceção específica aqui
            throw new RuntimeException("Múltiplos usuários encontrados com o mesmo nome: " + nomeUsuario);
        } else {
            return usuarios.get(0); // Retorna o único usuário encontrado
        }
    } finally {
        em.close();
    }
}

	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Usuario> listByName(String nome) throws SQLException {
		Criteria criteria = getSession().createCriteria(Usuario.class);
		criteria.add(Restrictions.like("nome", "%" + nome + "%"));

		return criteria.list();
	}

	public void delete(Usuario usuario) throws SQLException {
		EntityManager em = getEntityManager();

		try {
			em.getTransaction().begin();
			Usuario c = em.find(Usuario.class, usuario.getId());
			em.remove(c);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	@SuppressWarnings("unchecked")
	public List<Usuario> listar() throws SQLException {
		EntityManager em = getEntityManager();
		try {
			Query q = em.createQuery("select object(v) from Usuario as v");
			return q.getResultList();
		} finally {
			em.close();
		}
	}
}
