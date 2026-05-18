package br.com.frutarivideira.view.tablemodel;

import java.awt.Button;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.reflect.Field;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

import javax.swing.table.AbstractTableModel;

import br.com.frutarivideira.controller.VendaController;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.view.relatorio.TelaItemsVenda;
import br.com.frutarivideira.viewHelper.VendaViewHelper;

public class VendaTableModel extends AbstractTableModel implements PropertyChangeListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private VendaManager manager;
	//private DecimalFormat decimalFormat = new DecimalFormat("#.00");
	
	public VendaTableModel(VendaManager manager) {
		super();
		this.manager = manager;
		manager.getPropertyChangeSupport().addPropertyChangeListener(this);
		for (VendaViewHelper vendaViewHelper : manager.getListaVenda()) {
			vendaViewHelper.getPropertyChangeSupport().addPropertyChangeListener(this);
		}
	}

	@Override
	public int getRowCount() {
		return manager.getListaVenda().size(); 
	}

	@Override
	public int getColumnCount() {
		Field[] atributos = VendaViewHelper.class.getDeclaredFields();
		int cout = atributos.length - 4;
		return cout;
	}

    public VendaViewHelper getValueAt(int row) {
        return manager.getListaVenda().get(row);
    }

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
        case 0:
            return getValueAt(rowIndex).getId();
        case 1:
            return getValueAt(rowIndex).getCodigoNotaFiscal();
        case 2:
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            return dateFormat.format(getValueAt(rowIndex).getDataVenda());
        case 3:
        	return getValueAt(rowIndex).getTotalVenda();
            //return decimalFormat.format(getValueAt(rowIndex).getTotalVenda());
        case 4:
            return getValueAt(rowIndex).getFormaPagamento().getDescricao();
        case 5:
            return getValueAt(rowIndex).getCaixa().getDescricao().getDescricao();
        case 6:
            return getValueAt(rowIndex).getButton();
        }
        return null;
	}
	
	@Override
	public void setValueAt(Object value, int rowIndex, int columnIndex) {
		VendaViewHelper fechamentoCaixa = manager.getListaVenda().get(rowIndex);
		if (columnIndex == 6) {
			mostraItemsVenda(fechamentoCaixa);
		}
	}
	
	public void mostraItemsVenda(VendaViewHelper fechamentoCaixa) {
		VendaController vController = new VendaController();

		Venda vendaTemp = null;
		try {
			vendaTemp = vController.consultar(fechamentoCaixa.getId());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		TelaItemsVenda telaItemsVenda = new TelaItemsVenda();
		telaItemsVenda.setVisible(true);
		
		telaItemsVenda.listarItemVenda(vendaTemp);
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
            return String.class;
        case 4:
            return String.class;
        case 5:
            return String.class;
        case 6:
            return Button.class;
        }
        return Object.class;
    }
	
    @Override
    public String getColumnName(int column) {
        switch (column) {
        case 0:
            return "ID";
        case 1:
            return "Codigo Nota";
        case 2:
            return "Data Venda";
        case 3:
            return "Total Venda";
        case 4:
            return "Forma Pagamento";
        case 5:
            return "Caixa";
        case 6:
            return "Item Venda";
        }
        return null;
    }
	
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (evt.getSource() == manager) {
			if (evt.getPropertyName().equals("listaVenda")) {
				((VendaViewHelper)evt.getNewValue()).getPropertyChangeSupport().addPropertyChangeListener(this);
			}
			fireTableDataChanged();
		} else if (evt.getSource() instanceof VendaViewHelper) {
			int index = this.manager.getListaVenda().indexOf(evt.getSource());
			fireTableRowsUpdated(index, index);
		}
	}
}