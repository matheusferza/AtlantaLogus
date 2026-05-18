package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.VendaDAO;
import br.com.frutarivideira.model.Venda;

public class VendaController {
	VendaDAO vDAO;
	public Venda salvar(Venda venda) throws SQLException {
		vDAO = new VendaDAO();
		return vDAO.salvar(venda);
	}
	
	public Venda alterar(Venda venda) throws SQLException {
		vDAO = new VendaDAO();
		return vDAO.salvar(venda);
	}
	
	public Venda consultar(int venda) throws SQLException {
		vDAO = new VendaDAO();
		return vDAO.getById(venda);
	}
	
	public List<Venda> listarByNome(String nome) throws SQLException {
		List<Venda> listaVendas = null;
		vDAO = new VendaDAO();
		listaVendas = vDAO.listByName(nome);
		return listaVendas;
	}
	
	public List<Venda> listar() throws SQLException {
		vDAO = new VendaDAO();
		return vDAO.listar();
	}
	
	public void excluir(Venda venda) throws SQLException {
		vDAO = new VendaDAO();
		vDAO.delete(venda);
	}
	
	public List<Venda> listarByDate(String data) throws SQLException {
		vDAO = new VendaDAO();
		return vDAO.listarByDate(data);
	}
}
