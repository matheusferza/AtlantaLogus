package br.com.frutarivideira.view.tablemodel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import br.com.frutarivideira.model.Produto;

public class ProdutoTableModel extends AbstractTableModel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Produto> produtos;
	private String[] colunas = new String[] { "ID", "Descriçao", "Preço Un.", "Quantidade", "Marca" };
	
	public ProdutoTableModel(List<Produto> produtos) {
		this.produtos = produtos;
	}

	public ProdutoTableModel() {
		this.produtos = new ArrayList<Produto>();
	}

	public int getRowCount() {
		return produtos.size();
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

	public void setValueAt(Produto aValue, int rowIndex) {
		Produto produto = produtos.get(rowIndex);

		produto.setId(aValue.getId());
		produto.setDescricao(aValue.getDescricao());
		produto.setPrecoVenda(aValue.getPrecoVenda());
		produto.setQuantidade(aValue.getQuantidade());
		produto.setMarca(aValue.getMarca());

		fireTableCellUpdated(rowIndex, 0);
		fireTableCellUpdated(rowIndex, 1);
		fireTableCellUpdated(rowIndex, 2);
		fireTableCellUpdated(rowIndex, 3);
		fireTableCellUpdated(rowIndex, 4);
	}

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		Produto produto = produtos.get(rowIndex);

		switch (columnIndex) {
		case 0:
			produto.setId(aValue.hashCode());
		case 1:
			produto.setDescricao(aValue.toString());
		case 2:
			produto.setPrecoVenda(new BigDecimal(aValue.toString()));
		case 3:
			produto.setQuantidade(new BigDecimal(aValue.toString()));
		case 4:
			produto.setMarca(aValue.toString());
		default:
			System.err.println("�ndice da coluna inv�lido");
		}
		fireTableCellUpdated(rowIndex, columnIndex);
	}

	public Object getValueAt(int rowIndex, int columnIndex) {
		Produto produtoSelecionado = produtos.get(rowIndex);
		String valueObject = null;
		switch (columnIndex) {
		case 0:
			valueObject = String.valueOf(produtoSelecionado.getId());
			break;
		case 1:
			valueObject = produtoSelecionado.getDescricao();
			break;
		case 2:
			valueObject = String.valueOf(produtoSelecionado.getPrecoVenda());
			break;
		case 3:
			valueObject = String.valueOf(produtoSelecionado.getQuantidade());
			break;
		case 4:
			valueObject = produtoSelecionado.getMarca();
			break;
		default:
			System.err.println("�ndice inv�lido para propriedade do bean Produto.class");
		}

		return valueObject;
	}

	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return false;
	}

	public Produto getProduto(int indiceLinha) {
		return produtos.get(indiceLinha);
	}

	public void addProduto(Produto u) {
		produtos.add(u);

		int ultimoIndice = getRowCount() - 1;

		fireTableRowsInserted(ultimoIndice, ultimoIndice);
	}

	public void removeProduto(int indiceLinha) {
		produtos.remove(indiceLinha);

		fireTableRowsDeleted(indiceLinha, indiceLinha);
	}

	public void addListaDeProdutos(List<Produto> novosProdutos) {
		int tamanhoAntigo = getRowCount();
		produtos.addAll(novosProdutos);
		fireTableRowsInserted(tamanhoAntigo, getRowCount() - 1);
	}

	public void limpar() {
		produtos.clear();
		fireTableDataChanged();
	}

	public boolean isEmpty() {
		return produtos.isEmpty();
	}
}