package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.ItemVendaDAO;
import br.com.frutarivideira.model.ItemVenda;

public class ItemVendaController {
	ItemVendaDAO vDAO;
	public ItemVenda salvar(ItemVenda itemVenda) throws SQLException {
		vDAO = new ItemVendaDAO();
		return vDAO.salvar(itemVenda);
	}
	
	public ItemVenda alterar(ItemVenda itemVenda) throws SQLException {
		vDAO = new ItemVendaDAO();
		return vDAO.salvar(itemVenda);
	}
	
	public ItemVenda consultar(ItemVenda itemVenda) throws SQLException {
		vDAO = new ItemVendaDAO();
		return vDAO.getById(itemVenda.getId());
	}
	
	public List<ItemVenda> listarByNome(String nome) throws SQLException {
		List<ItemVenda> listaItemVendas = null;
		vDAO = new ItemVendaDAO();
		listaItemVendas = vDAO.listByName(nome);
		return listaItemVendas;
	}
	
	public List<ItemVenda> listar(ItemVenda itemVenda) throws SQLException {
		vDAO = new ItemVendaDAO();
		return vDAO.listar();
	}
	
	public void excluir(ItemVenda itemVenda) throws SQLException {
		vDAO = new ItemVendaDAO();
		vDAO.delete(itemVenda);
	}
}
