package br.com.frutarivideira.view.tablemodel;

import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

import br.com.frutarivideira.viewHelper.VendaViewHelper;

public class VendaManager {
	private PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);
	private List<VendaViewHelper> listaVenda = new ArrayList<VendaViewHelper>();

	public PropertyChangeSupport getPropertyChangeSupport() {
		return propertyChangeSupport;
	}

	public void setPropertyChangeSupport(PropertyChangeSupport propertyChangeSupport) {
		this.propertyChangeSupport = propertyChangeSupport;
	}

	public List<VendaViewHelper> getListaVenda() {
		return listaVenda;
	}

	public void setListaVenda(List<VendaViewHelper> listaVenda) {
		this.listaVenda = listaVenda;
	}

	public void addVendaViewHelper(VendaViewHelper vendaViewHelper) {
		listaVenda.add(vendaViewHelper);
		vendaViewHelper.setManager(this);
		propertyChangeSupport.firePropertyChange("listavenda", null, vendaViewHelper);
	}

	public void setAsSelecionado(VendaViewHelper pVendaViewHelper) {
		for (VendaViewHelper vendaViewHelper : listaVenda) {
			vendaViewHelper.setSelecionado(vendaViewHelper.getSelecionado());
		}
	}
}
