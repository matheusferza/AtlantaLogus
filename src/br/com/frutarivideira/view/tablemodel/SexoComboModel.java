package br.com.frutarivideira.view.tablemodel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;
import javax.swing.ComboBoxModel;

import br.com.frutarivideira.enums.SexoEnum;
import br.com.frutarivideira.model.Sexo;
 
public class SexoComboModel extends AbstractListModel<Object> implements ComboBoxModel<Object> {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Sexo> listSexo;
    private Sexo selectedSexo;
    private final static int FIRSTINDEX = 0;
 
    public SexoComboModel() {
        this.listSexo = new ArrayList<Sexo>();
    }
     
    public SexoComboModel(List<Sexo> listSexo) {
        this();
        this.listSexo.addAll(listSexo);
        if (getSize() > 0) {
            setSelectedItem(this.listSexo.get(FIRSTINDEX));
        }
    }
     
    public SexoComboModel(SexoEnum[] listSexo2) {
        this();
        for (int i = 0; i < listSexo2.length; i++) {
        	SexoEnum sexoEnum = listSexo2[i];
        	Sexo sexoTemp = new Sexo();
        	sexoTemp.setId(i +1);
        	sexoTemp.setDescricao(sexoEnum.getSexo(i).name());
        	this.listSexo.add(sexoTemp);
		}
        if (getSize() > 0) {
            setSelectedItem(this.listSexo.get(FIRSTINDEX));
        }
	}

	@Override
    public Object getElementAt(int index) {
        return listSexo.get(index);
    }
 
    @Override
    public int getSize() {
        return listSexo.size();
    }
 
    @Override
    public Object getSelectedItem() {
        return selectedSexo;
    }
 
    @Override
    public void setSelectedItem(Object anItem) {
        selectedSexo = (Sexo) anItem;
    }
     
    public void addSexo(Sexo sexo) {
        listSexo.add(sexo);
        fireIntervalAdded(this, getSize() - 1, getSize() - 1);
        setSelectedItem(listSexo.get(getSize() - 1));
    }
     
    public void addListSexo(List<Sexo> sexo) {
        int primeiraLinha = getSize();
        listSexo.addAll(sexo);
        fireIntervalAdded(this, primeiraLinha, primeiraLinha  + sexo.size());
        setSelectedItem(listSexo.get(getSize() - 1));
    }
     
    public void removeSexo() {
        listSexo.remove(getSelectedItem());
        fireIntervalRemoved(this, FIRSTINDEX, getSize() - 1);
        setSelectedItem(listSexo.get(FIRSTINDEX));
    }
     
    public void clear() {
        listSexo.clear();
        fireContentsChanged(this, FIRSTINDEX, getSize() - 1);
    }
}