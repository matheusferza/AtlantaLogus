package br.com.frutarivideira.view.tablemodel;

import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

import br.com.frutarivideira.viewHelper.ItemVendaViewHelper;


public class ItemVendaManager {
	private PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);
	private List<ItemVendaViewHelper> listaItemVenda = new ArrayList<ItemVendaViewHelper>();

	public PropertyChangeSupport getPropertyChangeSupport() {
		return propertyChangeSupport;
	}

	public void setPropertyChangeSupport(PropertyChangeSupport propertyChangeSupport) {
		this.propertyChangeSupport = propertyChangeSupport;
	}

	public List<ItemVendaViewHelper> getListaItemVenda() {
		return listaItemVenda;
	}

	public void setListaItemVenda(List<ItemVendaViewHelper> listaItemVenda) {
		this.listaItemVenda = listaItemVenda;
	}

	public void addItemVenda(ItemVendaViewHelper itemVenda) {
		listaItemVenda.add(itemVenda);
		itemVenda.setManager(this);
		propertyChangeSupport.firePropertyChange("listavenda", null, itemVenda);
	}
}
