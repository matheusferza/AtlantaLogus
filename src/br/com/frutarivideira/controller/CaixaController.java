package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.CaixaDAO;
import br.com.frutarivideira.model.Caixa;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Status;
import br.com.frutarivideira.model.Venda;

public class CaixaController {
	CaixaDAO vDAO;
	public Caixa salvar(Caixa caixa) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.salvar(caixa);
	}
	
	public Caixa alterar(Caixa caixa) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.salvar(caixa);
	}
	
	public Caixa consultar(int caixa) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.getById(caixa);
	}
	
	public List<Caixa> listarByNome(String nome) throws SQLException {
		List<Caixa> listaCaixas = null;
		vDAO = new CaixaDAO();
		listaCaixas = vDAO.listByName(nome);
		return listaCaixas;
	}
	
	public List<Caixa> listar() throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.listar();
	}
	
	public void excluir(Caixa caixa) throws SQLException {
		vDAO = new CaixaDAO();
		vDAO.delete(caixa);
	}

	public List<Venda> getByStatus(Status status) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.getByStatus(status.getId());
	}
	
	public Caixa getCaixaByStatus(Funcionario funcionario) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.getCaixaByStatus(funcionario);
	}
	
	
	public Caixa getCaixaByFuncionario(Funcionario funcionario) throws SQLException {
		vDAO = new CaixaDAO();
		return vDAO.getCaixaByFuncionario(funcionario);
	}
}
