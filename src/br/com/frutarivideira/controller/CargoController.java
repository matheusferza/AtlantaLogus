package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.CargoDAO;
import br.com.frutarivideira.model.Cargo;

public class CargoController {
	CargoDAO vDAO;
	public Cargo salvar(Cargo cargo) throws SQLException {
		vDAO = new CargoDAO();
		return vDAO.salvar(cargo);
	}
	
	public Cargo alterar(Cargo cargo) throws SQLException {
		vDAO = new CargoDAO();
		return vDAO.salvar(cargo);
	}
	
	public Cargo consultar(Cargo cargo) throws SQLException {
		vDAO = new CargoDAO();
		return vDAO.getById(cargo.getId());
	}
	
	public List<Cargo> listarByNome(String nome) throws SQLException {
		List<Cargo> listaCargos = null;
		vDAO = new CargoDAO();
		listaCargos = vDAO.listByName(nome);
		return listaCargos;
	}
	
	public List<Cargo> listar() throws SQLException {
		vDAO = new CargoDAO();
		return vDAO.listar();
	}
	
	public void excluir(Cargo cargo) throws SQLException {
		vDAO = new CargoDAO();
		vDAO.delete(cargo);
	}
}
