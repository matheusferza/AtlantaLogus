package br.com.frutarivideira.view.tablemodel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import br.com.frutarivideira.model.Funcionario;

public class FuncionarioTableModel extends AbstractTableModel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Funcionario> funcionarios;
	private String[] colunas = new String[] {"ID", "Nome", "Data Nascimento", "Sexo", "CPF", "RG", "Cargo", "Usuario", "Endereço"};
		
	public FuncionarioTableModel(List<Funcionario> funcionarios) {
		this.funcionarios = funcionarios;
	}

	public FuncionarioTableModel() {
		this.funcionarios = new ArrayList<Funcionario>();
	}

	public int getRowCount() {
		return funcionarios.size();
	}

	public int getColumnCount() {
		return colunas.length;
	}

	@Override
	public String getColumnName(int columnIndex) {
		return colunas[columnIndex];
	}

	@Override
	public Class<?> getColumnClass(int columnIndex) {
		return String.class;
	}

	public void setValueAt(Funcionario aValue, int rowIndex) {
		Funcionario funcionario = funcionarios.get(rowIndex);
		
		funcionario.setId(aValue.getId());
		funcionario.setNome(aValue.getNome());
		funcionario.setDataNascimento(aValue.getDataNascimento());
		funcionario.setSexo(aValue.getSexo());
		funcionario.setCpf(aValue.getCpf());
		funcionario.setRg(aValue.getRg());
		funcionario.setCargo(aValue.getCargo());
		funcionario.setUsuario(aValue.getUsuario());
		funcionario.setEndereco(aValue.getEndereco());
		
		fireTableCellUpdated(rowIndex, 0);
		fireTableCellUpdated(rowIndex, 1);
		fireTableCellUpdated(rowIndex, 2);
		fireTableCellUpdated(rowIndex, 3);
		fireTableCellUpdated(rowIndex, 4);
		fireTableCellUpdated(rowIndex, 5);
		fireTableCellUpdated(rowIndex, 6);
		fireTableCellUpdated(rowIndex, 7);
		fireTableCellUpdated(rowIndex, 8);
	}

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		Funcionario funcionario = funcionarios.get(rowIndex);
		switch (columnIndex) {
		case 0:
			funcionario.setId(aValue.hashCode());
		case 1:
			funcionario.setNome(aValue.toString());
		case 2:
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			try {
				funcionario.setDataNascimento(dateFormat.parse(aValue.toString()));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		case 3:
			funcionario.getSexo().setDescricao(aValue.toString());
		case 4:
			funcionario.setCpf(aValue.toString());
		case 5:
			funcionario.setRg(aValue.toString());
		case 6:
			funcionario.getCargo().setDescricao(aValue.toString());
		case 7:
			funcionario.getUsuario().setUsuario(aValue.toString());
		case 8:
			funcionario.getEndereco().setRua(aValue.toString());
		default:
			System.err.println("�ndice da coluna inv�lido");
		}
		fireTableCellUpdated(rowIndex, columnIndex);
	}

	public Object getValueAt(int rowIndex, int columnIndex) {
		Funcionario funcionarioSelecionado = funcionarios.get(rowIndex);
		String valueObject = null;
		switch (columnIndex) {
		case 0:
			valueObject = String.valueOf(funcionarioSelecionado.getId());
			break;
		case 1:
			valueObject = funcionarioSelecionado.getNome();
			break;
		case 2:
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date dataNasc = funcionarioSelecionado.getDataNascimento(); 
			String dataNascFormat = dateFormat.format(dataNasc);
			valueObject = dataNascFormat;
			break;
		case 3:
			valueObject = funcionarioSelecionado.getSexo().getDescricao();
			break;
		case 4:
			valueObject = funcionarioSelecionado.getCpf();
			break;
		case 5:
			valueObject = funcionarioSelecionado.getRg();
			break;
		case 6:
			valueObject = funcionarioSelecionado.getCargo().getDescricao();
			break;
		case 7:
			valueObject = funcionarioSelecionado.getUsuario().getUsuario();
			break;
		case 8:
			valueObject = funcionarioSelecionado.getEndereco().getRua();
			break;
		default:
			System.err.println("�ndice inv�lido para propriedade do bean Funcionario.class");
		}

		return valueObject;
	}

	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return false;
	}

	public Funcionario getFuncionario(int indiceLinha) {
		return funcionarios.get(indiceLinha);
	}

	public void addFuncionario(Funcionario u) {
		funcionarios.add(u);

		int ultimoIndice = getRowCount() - 1;

		fireTableRowsInserted(ultimoIndice, ultimoIndice);
	}

	public void removeFuncionario(int indiceLinha) {
		funcionarios.remove(indiceLinha);

		fireTableRowsDeleted(indiceLinha, indiceLinha);
	}

	public void addListaDeFuncionarios(List<Funcionario> novosFuncionarios) {
		int tamanhoAntigo = getRowCount();
		funcionarios.addAll(novosFuncionarios);
		fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
	}

	public void limpar() {
		funcionarios.clear();
		fireTableDataChanged();
	}

	public boolean isEmpty() {
		return funcionarios.isEmpty();
	}
}