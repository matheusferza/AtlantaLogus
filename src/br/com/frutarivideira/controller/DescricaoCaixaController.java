package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.DescricaoCaixaDAO;
import br.com.frutarivideira.model.DescricaoCaixa;

public class DescricaoCaixaController {
	DescricaoCaixaDAO vDAO;
	public DescricaoCaixa salvar(DescricaoCaixa descricaoCaixa) throws SQLException {
		vDAO = new DescricaoCaixaDAO();
		return vDAO.salvar(descricaoCaixa);
	}
	
	public DescricaoCaixa alterar(DescricaoCaixa descricaoCaixa) throws SQLException {
		vDAO = new DescricaoCaixaDAO();
		return vDAO.salvar(descricaoCaixa);
	}
	
	public DescricaoCaixa consultar(DescricaoCaixa descricaoCaixa) throws SQLException {
		vDAO = new DescricaoCaixaDAO();
		return vDAO.getById(descricaoCaixa.getId());
	}
	
	public List<DescricaoCaixa> listarByNome(String nome) throws SQLException {
		List<DescricaoCaixa> listaDescricaoCaixas = null;
		vDAO = new DescricaoCaixaDAO();
		listaDescricaoCaixas = vDAO.listByName(nome);
		return listaDescricaoCaixas;
	}
	
	public List<DescricaoCaixa> listar() throws SQLException {
		vDAO = new DescricaoCaixaDAO();
		return vDAO.listar();
	}
	
	public void excluir(DescricaoCaixa descricaoCaixa) throws SQLException {
		vDAO = new DescricaoCaixaDAO();
		vDAO.delete(descricaoCaixa);
	}
}
