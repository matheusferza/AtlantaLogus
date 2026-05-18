package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.FormaPagamentoDAO;
import br.com.frutarivideira.model.FormaPagamento;

public class FormaPagamentoController {
	FormaPagamentoDAO vDAO;
	public FormaPagamento salvar(FormaPagamento formaPagamento) throws SQLException {
		vDAO = new FormaPagamentoDAO();
		return vDAO.salvar(formaPagamento);
	}
	
	public FormaPagamento alterar(FormaPagamento formaPagamento) throws SQLException {
		vDAO = new FormaPagamentoDAO();
		return vDAO.salvar(formaPagamento);
	}
	
	public FormaPagamento consultar(FormaPagamento formaPagamento) throws SQLException {
		vDAO = new FormaPagamentoDAO();
		return vDAO.getById(formaPagamento.getId());
	}
	
	public List<FormaPagamento> listarByNome(String nome) throws SQLException {
		List<FormaPagamento> listaFormaPagamentos = null;
		vDAO = new FormaPagamentoDAO();
		listaFormaPagamentos = vDAO.listByName(nome);
		return listaFormaPagamentos;
	}
	
	public List<FormaPagamento> listar() throws SQLException {
		vDAO = new FormaPagamentoDAO();
		return vDAO.listar();
	}
	
	public void excluir(FormaPagamento formaPagamento) throws SQLException {
		vDAO = new FormaPagamentoDAO();
		vDAO.delete(formaPagamento);
	}
}
