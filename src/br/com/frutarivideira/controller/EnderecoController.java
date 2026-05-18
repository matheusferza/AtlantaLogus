package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.EnderecoDAO;
import br.com.frutarivideira.model.Endereco;

public class EnderecoController {
	EnderecoDAO vDAO;
	public Endereco salvar(Endereco endereco) throws SQLException {
		vDAO = new EnderecoDAO();
		return vDAO.salvar(endereco);
	}
	
	public Endereco alterar(Endereco endereco) throws SQLException {
		vDAO = new EnderecoDAO();
		return vDAO.salvar(endereco);
	}
	
	public Endereco consultar(Endereco endereco) throws SQLException {
		vDAO = new EnderecoDAO();
		return vDAO.getById(endereco.getId());
	}
	
	public List<Endereco> listarByNome(String nome) throws SQLException {
		List<Endereco> listaEnderecos = null;
		vDAO = new EnderecoDAO();
		listaEnderecos = vDAO.listByName(nome);
		return listaEnderecos;
	}
	
	public List<Endereco> listar(Endereco endereco) throws SQLException {
		vDAO = new EnderecoDAO();
		return vDAO.listar();
	}
	
	public void excluir(Endereco endereco) throws SQLException {
		vDAO = new EnderecoDAO();
		vDAO.delete(endereco);
	}
}
