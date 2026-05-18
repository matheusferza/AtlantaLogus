package br.com.frutarivideira.view.tablemodel;

import java.util.ArrayList;
import java.util.List;
 
import javax.swing.AbstractListModel;
import javax.swing.ComboBoxModel;

import br.com.frutarivideira.model.UnidadeMedida;
 
public class UnidadeMedidaComboModel extends AbstractListModel<Object> implements ComboBoxModel<Object> {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<UnidadeMedida> listUnidadeMedida;
    private UnidadeMedida selectedUnidadeMedida;
    private final static int FIRSTINDEX = 0;
 
    public UnidadeMedidaComboModel() {
        this.listUnidadeMedida = new ArrayList<UnidadeMedida>();
    }
     
    public UnidadeMedidaComboModel(List<UnidadeMedida> listUnidadeMedida) {
        this();
        this.listUnidadeMedida.addAll(listUnidadeMedida);
        if (getSize() > 0) {
            setSelectedItem(this.listUnidadeMedida.get(FIRSTINDEX));
        }
    }
     
    @Override
    public Object getElementAt(int index) {
        return listUnidadeMedida.get(index);
    }
 
    @Override
    public int getSize() {
        return listUnidadeMedida.size();
    }
 
    @Override
    public Object getSelectedItem() {
        return selectedUnidadeMedida;
    }
 
    @Override
    public void setSelectedItem(Object anItem) {
        selectedUnidadeMedida = (UnidadeMedida) anItem;
    }
     
    public void addUnidadeMedida(UnidadeMedida unidadeMedida) {
        listUnidadeMedida.add(unidadeMedida);
        fireIntervalAdded(this, getSize() - 1, getSize() - 1);
        setSelectedItem(listUnidadeMedida.get(getSize() - 1));
    }
     
    public void addListUnidadeMedida(List<UnidadeMedida> unidadeMedida) {
        int primeiraLinha = getSize();
        listUnidadeMedida.addAll(unidadeMedida);
        fireIntervalAdded(this, primeiraLinha, primeiraLinha  + unidadeMedida.size());
        setSelectedItem(listUnidadeMedida.get(getSize() - 1));
    }
     
    public void removeUnidadeMedida() {
        listUnidadeMedida.remove(getSelectedItem());
        fireIntervalRemoved(this, FIRSTINDEX, getSize() - 1);
        setSelectedItem(listUnidadeMedida.get(FIRSTINDEX));
    }
     
    public void clear() {
        listUnidadeMedida.clear();
        fireContentsChanged(this, FIRSTINDEX, getSize() - 1);
    }
}