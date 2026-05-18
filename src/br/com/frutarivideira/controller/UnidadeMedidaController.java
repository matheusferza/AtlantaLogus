package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.UnidadeMedidaDAO;
import br.com.frutarivideira.model.UnidadeMedida;

public class UnidadeMedidaController {
	UnidadeMedidaDAO vDAO;
	public UnidadeMedida salvar(UnidadeMedida unidadeMedida) throws SQLException {
		vDAO = new UnidadeMedidaDAO();
		return vDAO.salvar(unidadeMedida);
	}
	
	public UnidadeMedida alterar(UnidadeMedida unidadeMedida) throws SQLException {
		vDAO = new UnidadeMedidaDAO();
		return vDAO.salvar(unidadeMedida);
	}
	
	public UnidadeMedida consultar(UnidadeMedida unidadeMedida) throws SQLException {
		vDAO = new UnidadeMedidaDAO();
		return vDAO.getById(unidadeMedida.getId());
	}
	
	public List<UnidadeMedida> listarByNome(String nome) throws SQLException {
		List<UnidadeMedida> listaUnidadeMedida = null;
		vDAO = new UnidadeMedidaDAO();
		listaUnidadeMedida = vDAO.listByName(nome);
		return listaUnidadeMedida;
	}
	
	public List<UnidadeMedida> listar() throws SQLException {
		vDAO = new UnidadeMedidaDAO();
		return vDAO.listar();
	}
	
	public void excluir(UnidadeMedida unidadeMedida) throws SQLException {
		vDAO = new UnidadeMedidaDAO();
		vDAO.delete(unidadeMedida);
	}
}
