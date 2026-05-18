package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.ProdutoDAO;
import br.com.frutarivideira.model.Produto;

public class ProdutoController {
	ProdutoDAO vDAO;

	public Produto salvar(Produto produto) throws SQLException {
		Produto pRetorno = null;
		vDAO = new ProdutoDAO();
		pRetorno = vDAO.salvar(produto);
		return pRetorno;
	}

	public Produto alterar(Produto produto) throws SQLException {
		Produto pRetorno = null;
		vDAO = new ProdutoDAO();
		pRetorno = vDAO.salvar(produto);
		return pRetorno;
	}

	public Produto consultar(Produto produto) throws SQLException {
		Produto pRetorno = null;
		vDAO = new ProdutoDAO();
		pRetorno = vDAO.getById(produto.getId());
		return pRetorno;
	}

	public List<Produto> listarByNome(String nome) throws SQLException {
		List<Produto> listaProdutos = null;
		vDAO = new ProdutoDAO();
		listaProdutos = vDAO.listByName(nome);
		return listaProdutos;
	}

	public List<Produto> listar() throws SQLException {
		List<Produto> listaProdutos = null;
		vDAO = new ProdutoDAO();
		listaProdutos = vDAO.listar();
		return listaProdutos;
	}

	public void excluir(Produto produto) throws SQLException {
		vDAO = new ProdutoDAO();
		vDAO.delete(produto);
	}
}
