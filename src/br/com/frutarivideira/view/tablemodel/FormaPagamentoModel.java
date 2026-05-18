package br.com.frutarivideira.view.tablemodel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;

import br.com.frutarivideira.model.FormaPagamento;

public class FormaPagamentoModel extends AbstractListModel<String> {// implements ComboBoxModel<Object> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<FormaPagamento> listFormaPagamento;
	private String[] strings;
	private final static int FIRSTINDEX = 0;

	public FormaPagamentoModel() {
		this.listFormaPagamento = new ArrayList<FormaPagamento>();
	}

	public FormaPagamentoModel(List<FormaPagamento> listFormaPagamento) {
		this();
		this.listFormaPagamento.addAll(listFormaPagamento);
		strings = new String[this.listFormaPagamento.size()];

		for (int i = 0; i < this.listFormaPagamento.size(); i++) {
			String string = listFormaPagamento.get(i).getId() + " - " + listFormaPagamento.get(i).getDescricao();
			strings[i] = string;
		}
	}

	public int getSize() {
		return strings.length;
	}

	public String getElementAt(int i) {
		return strings[i];
	}

	public void clear() {
		listFormaPagamento.clear();
		fireContentsChanged(this, FIRSTINDEX, getSize() - 1);
	}
}