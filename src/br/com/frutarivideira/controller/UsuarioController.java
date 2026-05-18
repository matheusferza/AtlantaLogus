package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.UsuarioDAO;
import br.com.frutarivideira.model.Usuario;

public class UsuarioController {
	UsuarioDAO vDAO;
	public Usuario salvar(Usuario usuario) throws SQLException {
		vDAO = new UsuarioDAO();
		return vDAO.salvar(usuario);
	}
	
	public Usuario alterar(Usuario usuario) throws SQLException {
		vDAO = new UsuarioDAO();
		return vDAO.salvar(usuario);
	}
	
	public Usuario consultar(int usuario) throws SQLException {
		vDAO = new UsuarioDAO();
		return vDAO.getById(usuario);
	}
	
	public Usuario getByName(String nome) throws SQLException {
		vDAO = new UsuarioDAO();
		return vDAO.getByName(nome);
	}
	
	public List<Usuario> listarByNome(String nome) throws SQLException {
		List<Usuario> listaUsuarios = null;
		vDAO = new UsuarioDAO();
		listaUsuarios = vDAO.listByName(nome);
		return listaUsuarios;
	}
	
	public List<Usuario> listar() throws SQLException {
		vDAO = new UsuarioDAO();
		return vDAO.listar();
	}
	
	public void excluir(Usuario usuario) throws SQLException {
		vDAO = new UsuarioDAO();
		vDAO.delete(usuario);
	}
}
