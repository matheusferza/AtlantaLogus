package br.com.frutarivideira.controller;

import java.sql.SQLException;
import java.util.List;

import br.com.frutarivideira.DAO.FuncionarioDAO;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Usuario;

public class FuncionarioController {
	FuncionarioDAO vDAO;

	public void salvar(Funcionario funcionario) throws SQLException {
		vDAO = new FuncionarioDAO();
		vDAO.salvar(funcionario);
	}

	public Funcionario alterar(Funcionario funcionario) throws SQLException {
		vDAO = new FuncionarioDAO();
		return vDAO.salvar(funcionario);
	}

	public Funcionario consultar(Funcionario funcionario) throws SQLException {
		vDAO = new FuncionarioDAO();
		return vDAO.getById(funcionario.getId());
	}

	public Funcionario getByUsuario(Usuario usuTemp) throws SQLException {
		vDAO = new FuncionarioDAO();
		return vDAO.getByUsuario(usuTemp);
	}

	public List<Funcionario> listarByNome(String nome) throws SQLException {
		vDAO = new FuncionarioDAO();
		return vDAO.listByName(nome);
	}

	public void excluir(Funcionario funcionario) throws SQLException {
		vDAO = new FuncionarioDAO();
		vDAO.delete(funcionario);
	}

	public List<Funcionario> listar() throws SQLException {
		vDAO = new FuncionarioDAO();
		return vDAO.listar();
	}
}
