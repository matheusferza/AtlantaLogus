package br.com.frutarivideira.view.tablemodel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;
import javax.swing.ComboBoxModel;

import br.com.frutarivideira.enums.CargoEnum;
import br.com.frutarivideira.model.Cargo;
 
public class CargoComboModel extends AbstractListModel<Object> implements ComboBoxModel<Object> {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Cargo> listCargo;
    private Cargo selectedCargo;
    private final static int FIRSTINDEX = 0;
 
    public CargoComboModel() {
        this.listCargo = new ArrayList<Cargo>();
    }
     
    public CargoComboModel(List<Cargo> listCargo) {
        this();
        this.listCargo.addAll(listCargo);
        if (getSize() > 0) {
            setSelectedItem(this.listCargo.get(FIRSTINDEX));
        }
    }

    public CargoComboModel(CargoEnum[] pListCargo) {
        this();
        for (int i = 0; i < pListCargo.length; i++) {
        	CargoEnum cargoEnum = pListCargo[i];
        	Cargo cargoTemp = new Cargo();
        	cargoTemp.setId(i +1);
        	cargoTemp.setDescricao(cargoEnum.getSexo(i).name());
        	this.listCargo.add(cargoTemp);
		}
        if (getSize() > 0) {
            setSelectedItem(this.listCargo.get(FIRSTINDEX));
        }
	}
    
    @Override
    public Object getElementAt(int index) {
        return listCargo.get(index);
    }
 
    @Override
    public int getSize() {
        return listCargo.size();
    }
 
    @Override
    public Object getSelectedItem() {
        return selectedCargo;
    }
 
    @Override
    public void setSelectedItem(Object anItem) {
        selectedCargo = (Cargo) anItem;
    }
     
    public void addCargo(Cargo cargo) {
        listCargo.add(cargo);
        fireIntervalAdded(this, getSize() - 1, getSize() - 1);
        setSelectedItem(listCargo.get(getSize() - 1));
    }
     
    public void addListCargo(List<Cargo> cargo) {
        int primeiraLinha = getSize();
        listCargo.addAll(cargo);
        fireIntervalAdded(this, primeiraLinha, primeiraLinha  + cargo.size());
        setSelectedItem(listCargo.get(getSize() - 1));
    }
     
    public void removeCargo() {
        listCargo.remove(getSelectedItem());
        fireIntervalRemoved(this, FIRSTINDEX, getSize() - 1);
        setSelectedItem(listCargo.get(FIRSTINDEX));
    }
     
    public void clear() {
        listCargo.clear();
        fireContentsChanged(this, FIRSTINDEX, getSize() - 1);
    }
}