package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.SexoDAO;
import br.com.frutarivideira.model.Sexo;

public class SexoController {
	SexoDAO vDAO;
	public Sexo salvar(Sexo sexo) throws SQLException {
		vDAO = new SexoDAO();
		return vDAO.salvar(sexo);
	}
	
	public Sexo alterar(Sexo sexo) throws SQLException {
		vDAO = new SexoDAO();
		return vDAO.salvar(sexo);
	}
	
	public Sexo consultar(Sexo sexo) throws SQLException {
		vDAO = new SexoDAO();
		return vDAO.getById(sexo.getId());
	}
	
	public List<Sexo> listarByNome(String nome) throws SQLException {
		List<Sexo> listaSexos = null;
		vDAO = new SexoDAO();
		listaSexos = vDAO.listByName(nome);
		return listaSexos;
	}
	
	public List<Sexo> listar() throws SQLException {
		vDAO = new SexoDAO();
		return vDAO.listar();
	}
	
	public void excluir(Sexo sexo) throws SQLException {
		vDAO = new SexoDAO();
		vDAO.delete(sexo);
	}
}
