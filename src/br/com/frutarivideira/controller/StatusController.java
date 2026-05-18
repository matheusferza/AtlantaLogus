package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.StatusDAO;
import br.com.frutarivideira.model.Status;

public class StatusController {
	StatusDAO vDAO;
	public Status salvar(Status status) throws SQLException {
		vDAO = new StatusDAO();
		return vDAO.salvar(status);
	}
	
	public Status alterar(Status status) throws SQLException {
		vDAO = new StatusDAO();
		return vDAO.salvar(status);
	}
	
	public Status consultar(Status status) throws SQLException {
		vDAO = new StatusDAO();
		return vDAO.getById(status.getId());
	}
	
	public List<Status> listarByNome(String nome) throws SQLException {
		List<Status> listaStatuss = null;
		vDAO = new StatusDAO();
		listaStatuss = vDAO.listByName(nome);
		return listaStatuss;
	}
	
	public List<Status> listar(Status status) throws SQLException {
		vDAO = new StatusDAO();
		return vDAO.listar();
	}
	
	public void excluir(Status status) throws SQLException {
		vDAO = new StatusDAO();
		vDAO.delete(status);
	}
}
