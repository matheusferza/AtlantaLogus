package br.com.frutarivideira.view.tablemodel;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.reflect.Field;

import javax.swing.table.AbstractTableModel;

import br.com.frutarivideira.viewHelper.ItemVendaViewHelper;

public class ItemVendaTableModel extends AbstractTableModel implements PropertyChangeListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private ItemVendaManager manager;

	public ItemVendaTableModel(ItemVendaManager manager) {
		super();
		this.manager = manager;
		manager.getPropertyChangeSupport().addPropertyChangeListener(this);
		for (ItemVendaViewHelper itemVenda : manager.getListaItemVenda()) {
			itemVenda.getPropertyChangeSupport().addPropertyChangeListener(this);
		}
	}

	@Override
	public int getRowCount() {
		return manager.getListaItemVenda().size(); 
	}

	@Override
	public int getColumnCount() {
		Field[] atributos = ItemVendaViewHelper.class.getDeclaredFields();
		int cout = atributos.length - 3;
		return cout;
	}

    public ItemVendaViewHelper getValueAt(int row) {
        return manager.getListaItemVenda().get(row);
    }

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch (columnIndex) {
        case 0:
            return getValueAt(rowIndex).getCodigo();
        case 1:
            return getValueAt(rowIndex).getProduto().getId();
        case 2:
        	return getValueAt(rowIndex).getProduto().getDescricao();
        case 3:
            return getValueAt(rowIndex).getQuantidade();
        case 4:
        	return getValueAt(rowIndex).getValorUnitario();
        case 5:
            return getValueAt(rowIndex).getValorTotal();
        }
        return null;
	}
		
	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return columnIndex == 6;
	}

    @Override
    public Class<?> getColumnClass(int column) {
        switch (column) {
        case 0:
            return int.class;
        case 1:
            return int.class;
        case 2:
            return String.class;
        case 3:
            return int.class;
        case 4:
            return String.class;
        case 5:
            return String.class;
        }
        return Object.class;
    }
	
    @Override
    public String getColumnName(int column) { 
        switch (column) {
        case 0:
            return "Item";
        case 1:
            return "Código";
        case 2:
            return "Produto";
        case 3:
            return "Qtde";
        case 4:
            return "Vl Un.";
        case 5:
            return "Total";
        }
        return null;
    }
	
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (evt.getSource() == manager) {
			if (evt.getPropertyName().equals("listaVenda")) {
				((ItemVendaViewHelper)evt.getNewValue()).getPropertyChangeSupport().addPropertyChangeListener(this);
			}
			fireTableDataChanged();
		} else if (evt.getSource() instanceof ItemVendaViewHelper) {
			int index = this.manager.getListaItemVenda().indexOf(evt.getSource());
			fireTableRowsUpdated(index, index);
		}
	}
}
